package br.com.saintseiya.entities;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.util.List;
import java.util.UUID;

@Getter
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class DetalheSaga {

    private String id;
    private UUID idSaga;
    private List<String> curiosidades;
    private List<String> eventosMarcantes;
    private List<String> linksMidia;
}
