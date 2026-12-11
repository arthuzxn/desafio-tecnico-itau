package br.com.arthur.desafio_tecnico_itau.Registry;

import br.com.arthur.desafio_tecnico_itau.dto.TransacaoMapper;
import br.com.arthur.desafio_tecnico_itau.dto.TransacaoRequest;
import br.com.arthur.desafio_tecnico_itau.model.Transacao;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

@Component
public class TransacaoRegistry {

    private final List<Transacao> listTransacoes = new ArrayList<>();
    @Autowired
    private TransacaoMapper transacaoMapper;

    public void deletarTransacoes(){
        listTransacoes.clear();
    }

    public void salvarTransacoes(TransacaoRequest transacaoRequest){
        listTransacoes.add(transacaoMapper.map(transacaoRequest));
    }

    public List<Transacao> listarTransacoes(){
        return List.copyOf(listTransacoes);
    }

}
