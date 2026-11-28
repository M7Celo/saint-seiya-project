package br.com.saintseiya.entities;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.util.UUID;

@Getter
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class Saga {

    private UUID idSaga;
    private String nomeSaga;
    private Integer ordemCronologica;
    private String descricaoSaga;
}
