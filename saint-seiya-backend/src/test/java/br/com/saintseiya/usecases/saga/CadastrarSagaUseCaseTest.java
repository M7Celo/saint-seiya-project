package br.com.saintseiya.usecases.saga;

import br.com.saintseiya.entities.Saga;
import br.com.saintseiya.usecases.exception.RegraNegocioException;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class CadastrarSagaUseCaseTest {

    @Mock
    private SagaGateway sagaGateway;

    @InjectMocks
    private CadastrarSagaUseCase cadastrarSagaUseCase;

    @Test
    @DisplayName("Deve cadastrar uma saga com sucesso quando nome e ordem cronológica forem únicos")
    void deveCadastrarSagaComSucesso() {

        Saga entrada = Saga.builder()
                .nomeSaga("Poseidon")
                .ordemCronologica(2)
                .descricaoSaga("Batalha nos Sete Mares")
                .build();

        when(sagaGateway.existePorNome("Poseidon")).thenReturn(false);
        when(sagaGateway.existePorOrdemCronologica(2)).thenReturn(false);
        when(sagaGateway.salvar(any(Saga.class))).thenAnswer(invocation -> invocation.getArgument(0));

        Saga resultado = cadastrarSagaUseCase.executar(entrada);

        assertNotNull(resultado);
        assertNotNull(resultado.getIdSaga());
        assertEquals("Poseidon", resultado.getNomeSaga());
        assertEquals(2, resultado.getOrdemCronologica());
        verify(sagaGateway, times(1)).salvar(any(Saga.class));
    }

    @Test
    @DisplayName("Deve lançar RegraNegocioException quando já existir saga com o mesmo nome")
    void deveLancarExcecaoQuandoNomeDuplicado() {

        Saga entrada = Saga.builder()
                .nomeSaga("Santuário")
                .ordemCronologica(1)
                .build();

        when(sagaGateway.existePorNome("Santuário")).thenReturn(true);

        RegraNegocioException exception = assertThrows(
                RegraNegocioException.class,
                () -> cadastrarSagaUseCase.executar(entrada)
        );

        assertTrue(exception.getMessage().contains("Santuário"));
        verify(sagaGateway, never()).salvar(any(Saga.class));
        verify(sagaGateway, never()).existePorOrdemCronologica(any());
    }

    @Test
    @DisplayName("Deve lançar RegraNegocioException quando já existir saga com a mesma ordem cronológica")
    void deveLancarExcecaoQuandoOrdemCronologicaDuplicada() {

        Saga entrada = Saga.builder()
                .nomeSaga("Hades")
                .ordemCronologica(1)
                .build();

        when(sagaGateway.existePorNome("Hades")).thenReturn(false);
        when(sagaGateway.existePorOrdemCronologica(1)).thenReturn(true);

        RegraNegocioException exception = assertThrows(
                RegraNegocioException.class,
                () -> cadastrarSagaUseCase.executar(entrada)
        );

        assertTrue(exception.getMessage().contains("1"));
        verify(sagaGateway, never()).salvar(any(Saga.class));
    }
}
