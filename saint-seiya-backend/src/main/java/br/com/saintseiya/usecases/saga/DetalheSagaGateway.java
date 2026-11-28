package br.com.saintseiya.usecases.saga;

import br.com.saintseiya.entities.DetalheSaga;

import java.util.Optional;
import java.util.UUID;

public interface DetalheSagaGateway {

    DetalheSaga salvar(DetalheSaga detalheSaga);

    Optional<DetalheSaga> buscarPorIdSaga(UUID idSaga);
}
