package br.com.saintseiya.adapters.gateways;

import br.com.saintseiya.entities.DetalheSaga;
import br.com.saintseiya.infrastructure.persistence.mongo.DetalheSagaDocument;
import br.com.saintseiya.infrastructure.persistence.mongo.DetalheSagaMongoRepository;
import br.com.saintseiya.usecases.saga.DetalheSagaGateway;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.Optional;
import java.util.UUID;

@Component
@RequiredArgsConstructor
public class DetalheSagaMongoGateway implements DetalheSagaGateway {

    private final DetalheSagaMongoRepository repository;

    @Override
    public DetalheSaga salvar(DetalheSaga detalheSaga) {
        DetalheSagaDocument document = paraDocument(detalheSaga);
        DetalheSagaDocument salvo = repository.save(document);
        return paraDomain(salvo);
    }

    @Override
    public Optional<DetalheSaga> buscarPorIdSaga(UUID idSaga) {
        return repository.findByIdSaga(idSaga).map(this::paraDomain);
    }

    private DetalheSagaDocument paraDocument(DetalheSaga domain) {
        return DetalheSagaDocument.builder()
                .id(domain.getId())
                .idSaga(domain.getIdSaga())
                .curiosidades(domain.getCuriosidades())
                .eventosMarcantes(domain.getEventosMarcantes())
                .linksMidia(domain.getLinksMidia())
                .build();
    }

    private DetalheSaga paraDomain(DetalheSagaDocument document) {
        return DetalheSaga.builder()
                .id(document.getId())
                .idSaga(document.getIdSaga())
                .curiosidades(document.getCuriosidades())
                .eventosMarcantes(document.getEventosMarcantes())
                .linksMidia(document.getLinksMidia())
                .build();
    }
}
