package br.com.saintseiya.adapters.controllers.dto;

import br.com.saintseiya.entities.Saga;

import java.util.UUID;

public record SagaResponse(
        UUID idSaga,
        String nomeSaga,
        Integer ordemCronologica,
        String descricaoSaga
) {
    public static SagaResponse deDomain(Saga saga) {
        return new SagaResponse(
                saga.getIdSaga(),
                saga.getNomeSaga(),
                saga.getOrdemCronologica(),
                saga.getDescricaoSaga()
        );
    }
}
