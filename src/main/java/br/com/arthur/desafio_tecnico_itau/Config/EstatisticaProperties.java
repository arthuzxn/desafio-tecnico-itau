package br.com.arthur.desafio_tecnico_itau.Config;

import lombok.Getter;
import lombok.Setter;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

@Getter
@Setter
@Component
@ConfigurationProperties(prefix = "estatistica")
public class EstatisticaProperties {
    private Long segundos;
}
