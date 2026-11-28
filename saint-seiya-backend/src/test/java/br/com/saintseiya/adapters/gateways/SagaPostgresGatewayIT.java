package br.com.saintseiya.adapters.gateways;

import br.com.saintseiya.entities.Saga;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.jpa.test.autoconfigure.DataJpaTest;
import org.springframework.boot.jdbc.test.autoconfigure.AutoConfigureTestDatabase;
import org.springframework.boot.testcontainers.service.connection.ServiceConnection;
import org.springframework.context.annotation.Import;
import org.testcontainers.junit.jupiter.Container;
import org.testcontainers.junit.jupiter.Testcontainers;
import org.testcontainers.postgresql.PostgreSQLContainer;

import java.util.List;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;

@DataJpaTest
@Testcontainers
@AutoConfigureTestDatabase(replace = AutoConfigureTestDatabase.Replace.NONE)
@Import(SagaPostgresGateway.class)
class SagaPostgresGatewayIT {

    @Container
    @ServiceConnection
    static PostgreSQLContainer postgres = new PostgreSQLContainer("postgres:16-alpine");

    @Autowired
    private SagaPostgresGateway sagaPostgresGateway;

    @Test
    @DisplayName("Deve salvar uma saga no PostgreSQL e verificar existência por nome (case-insensitive) e ordem")
    void deveSalvarEVerificarExistenciaNoPostgres() {

        Saga novaSaga = Saga.builder()
                .idSaga(UUID.randomUUID())
                .nomeSaga("Poseidon")
                .ordemCronologica(2)
                .descricaoSaga("Batalha nos Sete Mares")
                .build();

        Saga salva = sagaPostgresGateway.salvar(novaSaga);

        assertNotNull(salva);
        assertEquals(novaSaga.getIdSaga(), salva.getIdSaga());
        assertTrue(sagaPostgresGateway.existePorNome("poseidon")); // Testa o IgnoreCase no SQL
        assertTrue(sagaPostgresGateway.existePorOrdemCronologica(2));
        assertFalse(sagaPostgresGateway.existePorNome("Saga Inexistente"));
    }

    @Test
    @DisplayName("Deve listar todas as sagas ordenadas de forma crescente pela ordem cronológica")
    void deveListarSagasOrdenadasPorOrdemCronologica() {

        Saga hades = Saga.builder()
                .idSaga(UUID.randomUUID())
                .nomeSaga("Hades")
                .ordemCronologica(3)
                .descricaoSaga("Guerra Santa no Submundo")
                .build();

        Saga asgard = Saga.builder()
                .idSaga(UUID.randomUUID())
                .nomeSaga("Asgard")
                .ordemCronologica(2)
                .descricaoSaga("Guerra no Norte")
                .build();

        sagaPostgresGateway.salvar(hades);
        sagaPostgresGateway.salvar(asgard);

        List<Saga> sagas = sagaPostgresGateway.listarTodas();

        assertEquals(2, sagas.size());
        assertEquals("Asgard", sagas.get(0).getNomeSaga());
        assertEquals("Hades", sagas.get(1).getNomeSaga());
    }
}
