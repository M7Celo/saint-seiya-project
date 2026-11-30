package br.com.saintseiya.usecases.patente;

import br.com.saintseiya.entities.Patente;
import br.com.saintseiya.usecases.exception.RegraNegocioException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
@RequiredArgsConstructor
public class CadastrarPatenteUseCase {

    private final PatenteGateway patenteGateway;

    public Patente executar(Patente entrada){
        if(patenteGateway.existePorNome(entrada.getNomePatente())){
            throw new RegraNegocioException("Já existe uma patente cadastrada com o nome: " + entrada.getNomePatente());
        }

        Patente patenteParaSalvar = Patente.builder()
                .idPatente(UUID.randomUUID())
                .nomePatente(entrada.getNomePatente())
                .nivelHierarquico(entrada.getNivelHierarquico())
                .exercitoDivindade(entrada.getExercitoDivindade())
                .build();

        return patenteGateway.salvar(patenteParaSalvar);
    }
}
