package br.com.saintseiya.adapters.gateways;

import br.com.saintseiya.entities.Patente;
import br.com.saintseiya.infrastructure.persistence.postgres.PatenteEntity;

import br.com.saintseiya.infrastructure.persistence.postgres.PatenteJpaRepository;
import br.com.saintseiya.usecases.patente.PatenteGateway;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
@RequiredArgsConstructor
public class PatentePostgresGateway implements PatenteGateway {

    private final PatenteJpaRepository repository;

    @Override
    public Patente salvar(Patente patente) {

        PatenteEntity entity = paraEntity(patente);
        PatenteEntity salva = repository.save(entity);
        return paraDomain(salva);
    }

    @Override
    public boolean existePorNome(String nomePatente) {
        return repository.existsByNomePatenteIgnoreCase(nomePatente);
    }

    @Override
    public List<Patente> listarTodas() {
        return repository.findAllByOrderByNivelHierarquicoAsc()
                .stream()
                .map(this::paraDomain)
                .toList();
    }

    private PatenteEntity paraEntity(Patente patente){
        return PatenteEntity.builder()
                .idPatente(patente.getIdPatente())
                .nomePatente(patente.getNomePatente())
                .nivelHierarquico(patente.getNivelHierarquico())
                .exercitoDivindade(patente.getExercitoDivindade())
                .build();
    }

    private Patente paraDomain(PatenteEntity entity){
        return Patente.builder()
                .idPatente(entity.getIdPatente())
                .nomePatente(entity.getNomePatente())
                .nivelHierarquico(entity.getNivelHierarquico())
                .exercitoDivindade(entity.getExercitoDivindade())
                .build();
    }
}
