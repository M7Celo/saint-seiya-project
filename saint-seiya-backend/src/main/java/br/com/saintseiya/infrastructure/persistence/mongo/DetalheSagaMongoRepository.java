package br.com.saintseiya.infrastructure.persistence.mongo;

import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.Optional;
import java.util.UUID;

public interface DetalheSagaMongoRepository extends MongoRepository<DetalheSagaDocument, String> {

    Optional<DetalheSagaDocument> findByIdSaga(UUID idSaga);
}
