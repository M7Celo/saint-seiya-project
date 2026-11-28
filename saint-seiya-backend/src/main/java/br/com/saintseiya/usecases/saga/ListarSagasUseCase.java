package br.com.saintseiya.usecases.saga;

import br.com.saintseiya.entities.Saga;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ListarSagasUseCase {

    private final SagaGateway sagaGateway;

    public List<Saga> executar() {
        return sagaGateway.listarTodas();
    }
}
