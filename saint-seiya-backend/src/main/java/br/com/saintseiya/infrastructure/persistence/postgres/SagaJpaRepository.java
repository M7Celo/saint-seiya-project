package br.com.saintseiya.infrastructure.persistence.postgres;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.UUID;

public interface SagaJpaRepository extends JpaRepository<SagaEntity, UUID> {

    boolean existsByNomeSagaIgnoreCase(String nomeSaga);

    boolean existsByOrdemCronologica(Integer ordemCronologica);

    List<SagaEntity> findAllByOrderByOrdemCronologicaAsc();
}
