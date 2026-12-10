package br.com.arthur.desafio_tecnico_itau.Service;
import br.com.arthur.desafio_tecnico_itau.Config.EstatisticaProperties;
import br.com.arthur.desafio_tecnico_itau.Registry.TransacaoRegistry;
import br.com.arthur.desafio_tecnico_itau.dto.TransacaoRequest;
import br.com.arthur.desafio_tecnico_itau.model.EstatisticaDTO;
import org.springframework.stereotype.Service;
import java.time.OffsetDateTime;
import java.util.DoubleSummaryStatistics;
import java.util.List;

@Service
public class EstatisticaService {

    private final TransacaoRegistry registry;
    private final EstatisticaProperties estatisticaProperties;

    public EstatisticaService(TransacaoRegistry registry, EstatisticaProperties estatisticaProperties) {
        this.registry = registry;
        this.estatisticaProperties = estatisticaProperties;
    }

    public EstatisticaDTO estatisticas(){
        OffsetDateTime limite = OffsetDateTime.now().minusSeconds(estatisticaProperties.getSegundos());

        List<TransacaoRequest> transacoes = registry
                .listarTransacoes()
                .stream()
                .filter(transacaoRequest -> !transacaoRequest.getDataHora().isBefore(limite))
                .toList();

        if(transacoes.isEmpty()){
            return new EstatisticaDTO(0L, 0.0, 0.0, 0.0, 0.0);
        }

        DoubleSummaryStatistics statistics= transacoes
                .stream()
                .mapToDouble(t-> t.getValor().doubleValue())
                .summaryStatistics();

        return new EstatisticaDTO(statistics.getCount(), statistics.getSum(), statistics.getAverage(), statistics.getMin(),  statistics.getMax());
    }
}
