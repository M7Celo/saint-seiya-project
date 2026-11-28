package br.com.saintseiya.adapters.gateways;

import br.com.saintseiya.entities.Saga;
import br.com.saintseiya.infrastructure.persistence.postgres.SagaEntity;
import br.com.saintseiya.infrastructure.persistence.postgres.SagaJpaRepository;
import br.com.saintseiya.usecases.saga.SagaGateway;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.UUID;

@Component
@RequiredArgsConstructor
public class SagaPostgresGateway implements SagaGateway {

    private final SagaJpaRepository repository;

    @Override
    public Saga salvar(Saga saga) {
        SagaEntity entity = paraEntity(saga);
        SagaEntity salva = repository.save(entity);
        return paraDomain(salva);
    }

    @Override
    public boolean existePorNome(String nome) {
        return repository.existsByNomeSagaIgnoreCase(nome);
    }

    @Override
    public boolean existePorOrdemCronologica(Integer ordemCronologica) {
        return repository.existsByOrdemCronologica(ordemCronologica);
    }

    @Override
    public boolean existePorId(UUID idSaga) {
        return repository.existsById(idSaga);
    }

    @Override
    public List<Saga> listarTodas() {
        return repository.findAllByOrderByOrdemCronologicaAsc()
                .stream()
                .map(this::paraDomain)
                .toList();
    }

    private SagaEntity paraEntity(Saga saga) {
        return SagaEntity.builder()
                .idSaga(saga.getIdSaga())
                .nomeSaga(saga.getNomeSaga())
                .ordemCronologica(saga.getOrdemCronologica())
                .descricaoSaga(saga.getDescricaoSaga())
                .build();
    }

    private Saga paraDomain(SagaEntity entity) {
        return Saga.builder()
                .idSaga(entity.getIdSaga())
                .nomeSaga(entity.getNomeSaga())
                .ordemCronologica(entity.getOrdemCronologica())
                .descricaoSaga(entity.getDescricaoSaga())
                .build();
    }
}
