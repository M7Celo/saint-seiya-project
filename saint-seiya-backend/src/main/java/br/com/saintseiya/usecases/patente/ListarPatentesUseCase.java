package br.com.saintseiya.usecases.patente;

import br.com.saintseiya.entities.Patente;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ListarPatentesUseCase {

    private final PatenteGateway patenteGateway;

    public List<Patente> executar() {
        return patenteGateway.listarTodas();
    }
}
