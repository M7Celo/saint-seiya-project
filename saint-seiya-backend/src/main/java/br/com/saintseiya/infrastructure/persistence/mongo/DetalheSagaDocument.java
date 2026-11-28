package br.com.saintseiya.infrastructure.persistence.mongo;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.index.Indexed;
import org.springframework.data.mongodb.core.mapping.Document;

import java.util.List;
import java.util.UUID;

@Document(collection = "detalhes_saga")
@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class DetalheSagaDocument {

    @Id
    private String id;

    @Indexed(unique = true)
    private UUID idSaga;

    private List<String> curiosidades;
    private List<String> eventosMarcantes;
    private List<String> linksMidia;
}
