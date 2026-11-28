package br.com.saintseiya.usecases.saga;

import br.com.saintseiya.entities.Saga;
import java.util.List;
import java.util.UUID;

public interface SagaGateway {

    Saga salvar(Saga saga);

    boolean existePorNome(String nome);

    boolean existePorOrdemCronologica(Integer ordemCronologica);

    List<Saga> listarTodas();

    boolean existePorId(UUID idSaga);

}
