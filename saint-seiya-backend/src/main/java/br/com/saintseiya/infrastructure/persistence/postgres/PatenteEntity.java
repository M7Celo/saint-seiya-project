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
@Table(name = "patente")
@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class PatenteEntity {

    @Id
    @Column(name = "id_patente")
    private UUID idPatente;

    @Column(name = "nome_patente", nullable = false, unique = true, length = 100)
    private String nomePatente;

    @Column(name = "nivel_hierarquico", nullable = false, unique = true)
    private Integer nivelHierarquico;

    @Column(name = "exercito_divindade", columnDefinition = "TEXT")
    private String exercitoDivindade;

}
