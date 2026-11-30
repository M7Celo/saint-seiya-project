package br.com.saintseiya.usecases.patente;

import br.com.saintseiya.entities.Patente;

import java.util.List;

public interface PatenteGateway {

    Patente salvar(Patente patente);
    boolean existePorNome(String nomePatente);
    List<Patente> listarTodas();
}
