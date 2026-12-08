package br.com.arthur.desafio_tecnico_itau.Service;

import br.com.arthur.desafio_tecnico_itau.Registry.TransacaoRegistry;
import br.com.arthur.desafio_tecnico_itau.dto.TransacaoRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.OffsetDateTime;
import java.util.List;

@Service
public class TransacaoService {

    @Autowired
    private TransacaoRegistry registry;

    public void validarTransacao(TransacaoRequest transacaoRequest){
        if(transacaoRequest.getValor().compareTo(BigDecimal.ZERO) <= 0){
            throw  new IllegalArgumentException("Erro: Isso não é uma transação válida, transações devem ter valores maiores do que 0.");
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
