package br.com.saintseiya.adapters.controllers.dto;

import br.com.saintseiya.entities.Patente;

import java.util.UUID;

public record PatenteResponse(
        UUID idPatente,
        String nomePatente,
        Integer nivelHierarquico,
        String exercitoDivindade
) {
    public static PatenteResponse deDomain(Patente patente) {
        return new PatenteResponse(
                patente.getIdPatente(),
                patente.getNomePatente(),
                patente.getNivelHierarquico(),
                patente.getExercitoDivindade()
        );
    }
}
