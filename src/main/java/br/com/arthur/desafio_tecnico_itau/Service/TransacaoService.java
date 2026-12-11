package br.com.arthur.desafio_tecnico_itau.Service;

import br.com.arthur.desafio_tecnico_itau.Registry.TransacaoRegistry;
import br.com.arthur.desafio_tecnico_itau.dto.TransacaoRequest;
import org.springframework.stereotype.Service;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

@Service
public class TransacaoService {

    private final TransacaoRegistry registry;

    public TransacaoService(TransacaoRegistry registry) {
        this.registry = registry;
    }

    public void validarTransacao(TransacaoRequest transacaoRequest){
        if(transacaoRequest.getValor().compareTo(BigDecimal.ZERO) < 0){
            throw  new IllegalArgumentException("Erro: Isso não é uma transação válida, transações deve ter valor maior ou igual a 0.");
        }
        if(transacaoRequest.getDataHora().isAfter(OffsetDateTime.now())){
            throw new IllegalArgumentException("Erro: Isso não é uma transação válida, transações não podem acontecer no futuro.");
        }
    }

    public void adicionarTransacao(TransacaoRequest transacaoRequest){
        validarTransacao(transacaoRequest);
        registry.salvarTransacoes(transacaoRequest);
    }

    public void deletarTransacoes(){
        registry.deletarTransacoes();
    }
}
