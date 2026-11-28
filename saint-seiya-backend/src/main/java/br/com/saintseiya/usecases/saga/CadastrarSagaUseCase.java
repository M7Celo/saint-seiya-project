package br.com.saintseiya.usecases.saga;

import br.com.saintseiya.entities.Saga;
import br.com.saintseiya.usecases.exception.RegraNegocioException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
@RequiredArgsConstructor
public class CadastrarSagaUseCase {

    private final SagaGateway sagaGateway;

    public Saga executar(Saga entrada) {
        if (sagaGateway.existePorNome(entrada.getNomeSaga())) {
            throw new RegraNegocioException("Já existe uma saga cadastrada com o nome: " + entrada.getNomeSaga());
        }

        if (sagaGateway.existePorOrdemCronologica(entrada.getOrdemCronologica())) {
            throw new RegraNegocioException("Já existe uma saga na ordem cronológica: " + entrada.getOrdemCronologica());
        }

        Saga novaSaga = Saga.builder()
                .idSaga(UUID.randomUUID())
                .nomeSaga(entrada.getNomeSaga())
                .ordemCronologica(entrada.getOrdemCronologica())
                .descricaoSaga(entrada.getDescricaoSaga())
                .build();

        return sagaGateway.salvar(novaSaga);
    }
}
