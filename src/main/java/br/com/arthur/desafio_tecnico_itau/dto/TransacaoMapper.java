package br.com.arthur.desafio_tecnico_itau.dto;


import br.com.arthur.desafio_tecnico_itau.model.Transacao;
import org.springframework.stereotype.Component;

@Component
public class TransacaoMapper {

    public Transacao map(TransacaoRequest transacaoRequest) {
        Transacao transacao = new Transacao();
        transacao.setValor(transacaoRequest.getValor());
        transacao.setDataHora(transacaoRequest.getDataHora());
        return transacao;
    }
}
