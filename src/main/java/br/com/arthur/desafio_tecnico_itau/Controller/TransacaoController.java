package br.com.arthur.desafio_tecnico_itau.Controller;

import br.com.arthur.desafio_tecnico_itau.Service.TransacaoService;
import br.com.arthur.desafio_tecnico_itau.dto.transacaoDTO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping(name = "/transacao")
public class TransacaoController {

    @Autowired
    private TransacaoService transacaoService;

    @PostMapping
    public ResponseEntity<Void> realizarTransacao(transacaoDTO transacaoRequisicao){
        transacaoDTO transacaoResposta = transacaoService.realizarTransacao(transacaoRequisicao);
        return ResponseEntity.ok().build();
    }

    @DeleteMapping
    public ResponseEntity<Void> deletarTransacoes(){
        return ResponseEntity.ok().build();
    }
}
