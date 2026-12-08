package br.com.arthur.desafio_tecnico_itau.Registry;

import br.com.arthur.desafio_tecnico_itau.dto.TransacaoRequest;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

@Component
public class TransacaoRegistry {

    private static final List<TransacaoRequest> listTransacoes = new ArrayList<>();

    public void deletarTransacoes(){
        listTransacoes.clear();
    }

    // CALCULAR ESTATISTICAS DOS ULTIMOS 60 SEGUNDOS
    public void limparTransacoes(){
    }

    public void salvarTransacoes(TransacaoRequest transacaoRequest){
        listTransacoes.add(transacaoRequest);
    }

}
