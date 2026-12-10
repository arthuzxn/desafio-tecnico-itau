package br.com.arthur.desafio_tecnico_itau.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.RequiredArgsConstructor;

@Data
@RequiredArgsConstructor
public class EstatisticaDTO {

    private final Long count;
    private final Double sum;
    private final Double avg;
    private final Double min;
    private final Double max;

}
