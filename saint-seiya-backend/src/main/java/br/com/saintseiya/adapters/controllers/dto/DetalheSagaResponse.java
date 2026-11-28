package br.com.saintseiya.adapters.controllers.dto;

import br.com.saintseiya.entities.DetalheSaga;

import java.util.List;
import java.util.UUID;

public record DetalheSagaResponse(
        String id,
        UUID idSaga,
        List<String> curiosidades,
        List<String> eventosMarcantes,
        List<String> linksMidia
) {
    public static DetalheSagaResponse deDomain(DetalheSaga domain) {
        return new DetalheSagaResponse(
                domain.getId(),
                domain.getIdSaga(),
                domain.getCuriosidades(),
                domain.getEventosMarcantes(),
                domain.getLinksMidia()
        );
    }
}
