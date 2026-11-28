package br.com.saintseiya.infrastructure.persistence.postgres;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.UUID;

@Entity
@Table(name = "saga")
@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class SagaEntity {

    @Id
    @Column(name = "id_saga")
    private UUID idSaga;

    @Column(name = "nome_saga", nullable = false, unique = true, length = 100)
    private String nomeSaga;

    @Column(name = "ordem_cronologica", nullable = false, unique = true)
    private Integer ordemCronologica;

    @Column(name = "descricao_saga", columnDefinition = "TEXT")
    private String descricaoSaga;
}
