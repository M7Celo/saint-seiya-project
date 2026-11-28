package br.com.saintseiya.usecases.saga;

import br.com.saintseiya.entities.DetalheSaga;
import br.com.saintseiya.usecases.exception.RegraNegocioException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class BuscarDetalheSagaUseCase {

    private final SagaGateway sagaGateway;
    private final DetalheSagaGateway detalheSagaGateway;

    public DetalheSaga executar(UUID idSaga) {
        if (!sagaGateway.existePorId(idSaga)) {
            throw new RegraNegocioException("Saga não encontrada para o ID: " + idSaga);
        }

        return detalheSagaGateway.buscarPorIdSaga(idSaga)
                .orElseGet(() -> DetalheSaga.builder()
                        .idSaga(idSaga)
                        .curiosidades(List.of())
                        .eventosMarcantes(List.of())
                        .linksMidia(List.of())
                        .build());
    }
}
