package br.com.arthur.desafio_tecnico_itau.dto;


import br.com.arthur.desafio_tecnico_itau.model.Transacao;
import org.springframework.stereotype.Component;

@Component
public class transacaoMapper {

    public Transacao map(TransacaoRequest transacaoDTO){
        Transacao transacao = new Transacao();
        transacao.setValor(transacaoDTO.getValor());
        transacao.setDataHora(transacaoDTO.getDataHora());
        return transacao;
    }

    public TransacaoRequest map(Transacao transacao){
        TransacaoRequest transacaoDTO = new TransacaoRequest();
        transacaoDTO.setValor(transacao.getValor());
        transacaoDTO.setDataHora(transacao.getDataHora());
        return transacaoDTO;
    }
}
