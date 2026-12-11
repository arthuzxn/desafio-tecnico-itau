package br.com.arthur.desafio_tecnico_itau.Config;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.Getter;
import lombok.Setter;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;
import org.springframework.validation.annotation.Validated;

@Getter
@Setter
@Component
@ConfigurationProperties(prefix = "estatistica")
@Validated
public class EstatisticaProperties {

    @NotNull
    @Positive
    private Long segundos;
}
