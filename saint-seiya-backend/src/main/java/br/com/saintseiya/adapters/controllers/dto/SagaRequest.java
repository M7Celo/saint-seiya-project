package br.com.saintseiya.adapters.controllers.dto;

import br.com.saintseiya.entities.Saga;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;

public record SagaRequest(

        @NotBlank(message = "O nome da saga é obrigatório.")
        @Size(max = 100, message = "O nome da saga deve ter no máximo 100 caracteres.")
        String nomeSaga,

        @NotNull(message = "A ordem cronológica é obrigatória.")
        @Positive(message = "A ordem cronológica deve ser maior que zero.")
        Integer ordemCronologica,

        String descricaoSaga
) {
    public Saga paraDomain() {
        return Saga.builder()
                .nomeSaga(nomeSaga != null ? nomeSaga.trim() : null)
                .ordemCronologica(ordemCronologica)
                .descricaoSaga(descricaoSaga != null && !descricaoSaga.isBlank() ? descricaoSaga.trim() : null)
                .build();
    }
}
