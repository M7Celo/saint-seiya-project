package br.com.saintseiya.adapters.controllers.dto;

import br.com.saintseiya.entities.Patente;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;

public record PatenteRequest(

        @NotBlank(message = "O nome da patente é obrigatório.")
        @Size(max = 100, message = "O nome da patente deve ter no máximo 100 caracteres.")
        String nomePatente,

        @NotNull(message = "O nível hierárquico é obrigatório.")
        @Positive(message = "O nível hierárquico deve ser maior que zero.")
        Integer nivelHierarquico,

        @NotBlank(message = "O exército ou divindade é obrigatório.")
        @Size(max = 100, message = "O exército ou divindade deve ter no máximo 100 caracteres.")
        String exercitoDivindade
) {
    public Patente paraDomain() {
        return Patente.builder()
                .nomePatente(nomePatente != null ? nomePatente.trim() : null)
                .nivelHierarquico(nivelHierarquico)
                .exercitoDivindade(exercitoDivindade != null ? exercitoDivindade.trim() : null)
                .build();
    }
}
