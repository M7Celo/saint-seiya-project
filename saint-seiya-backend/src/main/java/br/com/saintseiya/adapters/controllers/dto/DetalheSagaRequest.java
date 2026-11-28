package br.com.saintseiya.adapters.controllers.dto;

import br.com.saintseiya.entities.DetalheSaga;

import java.util.List;
import java.util.UUID;

public record DetalheSagaRequest(
        List<String> curiosidades,
        List<String> eventosMarcantes,
        List<String> linksMidia
) {
    public DetalheSaga paraDomain(UUID idSaga) {
        return DetalheSaga.builder()
                .idSaga(idSaga)
                .curiosidades(curiosidades)
                .eventosMarcantes(eventosMarcantes)
                .linksMidia(linksMidia)
                .build();
    }
}
