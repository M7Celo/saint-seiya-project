package br.com.saintseiya.infrastructure.persistence.postgres;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.UUID;

public interface PatenteJpaRepository extends JpaRepository<PatenteEntity, UUID> {

    boolean existsByNomePatenteIgnoreCase(String nomePatente);
    List<PatenteEntity> findAllByOrderByNivelHierarquicoAsc();
}
