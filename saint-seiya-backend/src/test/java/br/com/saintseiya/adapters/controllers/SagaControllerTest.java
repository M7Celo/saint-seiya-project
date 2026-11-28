package br.com.saintseiya.adapters.controllers;

import br.com.saintseiya.adapters.controllers.dto.SagaRequest;
import br.com.saintseiya.entities.Saga;
import br.com.saintseiya.usecases.exception.RegraNegocioException;
import br.com.saintseiya.usecases.saga.CadastrarSagaUseCase;
import br.com.saintseiya.usecases.saga.ListarSagasUseCase;
import tools.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import java.util.List;
import java.util.UUID;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(SagaController.class)
class SagaControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @MockitoBean
    private CadastrarSagaUseCase cadastrarSagaUseCase;

    @MockitoBean
    private ListarSagasUseCase listarSagasUseCase;

    @Test
    @DisplayName("POST /api/v1/sagas deve retornar 201 Created quando dados forem válidos")
    void deveCadastrarSagaComSucesso() throws Exception {
        SagaRequest request = new SagaRequest("Asgard", 2, "Batalha contra os Guerreiros Deuses");
        UUID idGerado = UUID.randomUUID();

        Saga sagaSalva = Saga.builder()
                .idSaga(idGerado)
                .nomeSaga("Asgard")
                .ordemCronologica(2)
                .descricaoSaga("Batalha contra os Guerreiros Deuses")
                .build();

        when(cadastrarSagaUseCase.executar(any(Saga.class))).thenReturn(sagaSalva);

        mockMvc.perform(post("/api/v1/sagas")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isCreated())
                .andExpect(header().exists("Location"))
                .andExpect(jsonPath("$.idSaga").value(idGerado.toString()))
                .andExpect(jsonPath("$.nomeSaga").value("Asgard"))
                .andExpect(jsonPath("$.ordemCronologica").value(2));
    }

    @Test
    @DisplayName("POST /api/v1/sagas deve retornar 400 Bad Request quando entrada violar Bean Validation")
    void deveRetornar400QuandoDadosInvalidos() throws Exception {
        SagaRequest requestInvalido = new SagaRequest("", 0, null);

        mockMvc.perform(post("/api/v1/sagas")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(requestInvalido)))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.title").value("Erro de Validação"))
                .andExpect(jsonPath("$.campos.nomeSaga").exists())
                .andExpect(jsonPath("$.campos.ordemCronologica").exists());

        verify(cadastrarSagaUseCase, never()).executar(any());
    }

    @Test
    @DisplayName("POST /api/v1/sagas deve retornar 422 Unprocessable Entity quando violar regra de negócio")
    void deveRetornar422QuandoViolarRegraNegocio() throws Exception {
        SagaRequest request = new SagaRequest("Santuário", 1, "Batalha das Doze Casas");

        when(cadastrarSagaUseCase.executar(any(Saga.class)))
                .thenThrow(new RegraNegocioException("Já existe uma saga cadastrada com o nome: Santuário"));

        mockMvc.perform(post("/api/v1/sagas")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isUnprocessableEntity())
                .andExpect(jsonPath("$.title").value("Violação de Regra de Negócio"))
                .andExpect(jsonPath("$.detail").value("Já existe uma saga cadastrada com o nome: Santuário"));
    }

    @Test
    @DisplayName("GET /api/v1/sagas deve retornar 200 OK com a lista de sagas")
    void deveListarTodasAsSagas() throws Exception {
        Saga santuario = Saga.builder()
                .idSaga(UUID.randomUUID())
                .nomeSaga("Santuário")
                .ordemCronologica(1)
                .build();

        when(listarSagasUseCase.executar()).thenReturn(List.of(santuario));

        mockMvc.perform(get("/api/v1/sagas"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.length()").value(1))
                .andExpect(jsonPath("$[0].nomeSaga").value("Santuário"));
    }
}
