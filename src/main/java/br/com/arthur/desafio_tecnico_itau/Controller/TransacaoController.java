package br.com.arthur.desafio_tecnico_itau.Controller;

import br.com.arthur.desafio_tecnico_itau.Service.TransacaoService;
import br.com.arthur.desafio_tecnico_itau.dto.TransacaoRequest;
import jakarta.validation.Valid;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@Slf4j
@RestController
@RequestMapping("/transacao")
public class TransacaoController {

    @Autowired
    private TransacaoService transacaoService;

    @PostMapping
    public ResponseEntity realizarTransacao(@RequestBody @Valid TransacaoRequest transacaoRequest){
        try{
            transacaoService.adicionarTransacao(transacaoRequest);
            log.info("Transação realizada com sucesso.");
            return ResponseEntity.status(HttpStatus.CREATED).build();
        }catch(IllegalArgumentException e){
            log.info("Um ou mais parâmetros não aceitos. "+e.getMessage());
            return ResponseEntity.status(HttpStatus.UNPROCESSABLE_ENTITY).build();
        }
        catch (Exception e){
            log.info("Erro no Json. "+e.getMessage());
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).build();
        }
    }

    @DeleteMapping
    public ResponseEntity deletarTransacoes(){
        transacaoService.deletarTransacoes();
        log.info("Transações deletadas.");
        return ResponseEntity.ok().build();
    }
}
