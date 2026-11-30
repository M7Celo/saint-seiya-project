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
public class Patente {

    private UUID idPatente;
    private String nomePatente;
    private Integer nivelHierarquico;
    private String exercitoDivindade;

}
