package br.com.saintseiya.adapters.controllers;

import br.com.saintseiya.adapters.controllers.dto.DetalheSagaRequest;
import br.com.saintseiya.adapters.controllers.dto.DetalheSagaResponse;
import br.com.saintseiya.adapters.controllers.dto.SagaRequest;
import br.com.saintseiya.adapters.controllers.dto.SagaResponse;
import br.com.saintseiya.entities.DetalheSaga;
import br.com.saintseiya.entities.Saga;
import br.com.saintseiya.usecases.saga.BuscarDetalheSagaUseCase;
import br.com.saintseiya.usecases.saga.CadastrarSagaUseCase;
import br.com.saintseiya.usecases.saga.ListarSagasUseCase;
import br.com.saintseiya.usecases.saga.SalvarDetalheSagaUseCase;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.util.UriComponentsBuilder;

import java.net.URI;
import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/v1/sagas")
@RequiredArgsConstructor
public class SagaController {

    private final CadastrarSagaUseCase cadastrarSagaUseCase;
    private final ListarSagasUseCase listarSagasUseCase;
    private final SalvarDetalheSagaUseCase salvarDetalheSagaUseCase;
    private final BuscarDetalheSagaUseCase buscarDetalheSagaUseCase;

    @PostMapping
    public ResponseEntity<SagaResponse> cadastrar(
            @RequestBody @Valid SagaRequest request,
            UriComponentsBuilder uriBuilder) {

        Saga sagaSalva = cadastrarSagaUseCase.executar(request.paraDomain());
        URI uri = uriBuilder.path("/api/v1/sagas/{id}").buildAndExpand(sagaSalva.getIdSaga()).toUri();

        return ResponseEntity.created(uri).body(SagaResponse.deDomain(sagaSalva));
    }

    @GetMapping
    public ResponseEntity<List<SagaResponse>> listarTodas() {
        List<SagaResponse> respostas = listarSagasUseCase.executar()
                .stream()
                .map(SagaResponse::deDomain)
                .toList();

        return ResponseEntity.ok(respostas);
    }

    @PutMapping("/{idSaga}/detalhes")
    public ResponseEntity<DetalheSagaResponse> salvarDetalhes(
            @PathVariable UUID idSaga,
            @RequestBody DetalheSagaRequest request) {

        DetalheSaga salvo = salvarDetalheSagaUseCase.executar(request.paraDomain(idSaga));
        return ResponseEntity.ok(DetalheSagaResponse.deDomain(salvo));
    }

    @GetMapping("/{idSaga}/detalhes")
    public ResponseEntity<DetalheSagaResponse> buscarDetalhes(@PathVariable UUID idSaga) {
        DetalheSaga detalhe = buscarDetalheSagaUseCase.executar(idSaga);
        return ResponseEntity.ok(DetalheSagaResponse.deDomain(detalhe));
    }

}
