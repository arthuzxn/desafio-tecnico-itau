package br.com.arthur.desafio_tecnico_itau.Controller;


import br.com.arthur.desafio_tecnico_itau.Service.EstatisticaService;
import br.com.arthur.desafio_tecnico_itau.model.EstatisticaDTO;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@Slf4j
@RestController
@RequestMapping("/estatistica")
public class EstatisticaController {

    @Autowired
    private EstatisticaService estatisticaService;

    @GetMapping
    public ResponseEntity<EstatisticaDTO> estatisticas(){
        log.info("Calculando as estatísticas...");
        return ResponseEntity.ok().body(estatisticaService.estatisticas());
    }


}
