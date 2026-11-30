package br.com.saintseiya.adapters.controllers;

import br.com.saintseiya.adapters.controllers.dto.PatenteRequest;
import br.com.saintseiya.adapters.controllers.dto.PatenteResponse;
import br.com.saintseiya.entities.Patente;
import br.com.saintseiya.usecases.patente.CadastrarPatenteUseCase;
import br.com.saintseiya.usecases.patente.ListarPatentesUseCase;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.util.UriComponentsBuilder;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/api/v1/patentes")
@RequiredArgsConstructor
public class PatenteController {

    private final ListarPatentesUseCase listarPatentesUseCase;
    private final CadastrarPatenteUseCase cadastrarPatenteUseCase;

    @PostMapping
    public ResponseEntity<PatenteResponse> cadastrar(
            @RequestBody @Valid PatenteRequest request,
            UriComponentsBuilder uriBuilder) {

        Patente patenteSalva = cadastrarPatenteUseCase.executar(request.paraDomain());
        URI uri = uriBuilder.path("/api/v1/patente/{id}").buildAndExpand(patenteSalva.getIdPatente()).toUri();

        return ResponseEntity.created(uri).body(PatenteResponse.deDomain(patenteSalva));
    }

    @GetMapping
    public ResponseEntity<List<PatenteResponse>> listarTodas() {
        List<PatenteResponse> respostas = listarPatentesUseCase.executar()
                .stream()
                .map(PatenteResponse::deDomain)
                .toList();

        return ResponseEntity.ok(respostas);
    }
}
