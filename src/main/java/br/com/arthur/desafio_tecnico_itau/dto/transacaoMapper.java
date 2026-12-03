package br.com.arthur.desafio_tecnico_itau.dto;


import br.com.arthur.desafio_tecnico_itau.model.Transacao;
import org.springframework.stereotype.Component;

@Component
public class transacaoMapper {

    public Transacao map(transacaoDTO transacaoDTO){
        Transacao transacao = new Transacao();
        transacao.setValor(transacaoDTO.getValor());
        transacao.setDataHora(transacaoDTO.getDataHora());
        return transacao;
    }

    public transacaoDTO map(Transacao transacao){
        transacaoDTO transacaoDTO = new transacaoDTO();
        transacaoDTO.setValor(transacao.getValor());
        transacaoDTO.setDataHora(transacao.getDataHora());
        return transacaoDTO;
    }
}
