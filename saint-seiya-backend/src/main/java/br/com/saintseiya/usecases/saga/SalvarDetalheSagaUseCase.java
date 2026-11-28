package br.com.saintseiya.usecases.saga;

import br.com.saintseiya.entities.DetalheSaga;
import br.com.saintseiya.usecases.exception.RegraNegocioException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class SalvarDetalheSagaUseCase {

    private final SagaGateway sagaGateway;
    private final DetalheSagaGateway detalheSagaGateway;

    public DetalheSaga executar(DetalheSaga entrada) {
        if (!sagaGateway.existePorId(entrada.getIdSaga())) {
            throw new RegraNegocioException("Saga não encontrada para o ID: " + entrada.getIdSaga());
        }

        String idExistente = detalheSagaGateway.buscarPorIdSaga(entrada.getIdSaga())
                .map(DetalheSaga::getId)
                .orElse(null);

        DetalheSaga detalheParaSalvar = DetalheSaga.builder()
                .id(idExistente)
                .idSaga(entrada.getIdSaga())
                .curiosidades(entrada.getCuriosidades() != null ? entrada.getCuriosidades() : List.of())
                .eventosMarcantes(entrada.getEventosMarcantes() != null ? entrada.getEventosMarcantes() : List.of())
                .linksMidia(entrada.getLinksMidia() != null ? entrada.getLinksMidia() : List.of())
                .build();

        return detalheSagaGateway.salvar(detalheParaSalvar);
    }
}
