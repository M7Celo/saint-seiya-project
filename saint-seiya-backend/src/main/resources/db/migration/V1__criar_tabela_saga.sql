CREATE TABLE saga (
                      id_saga UUID PRIMARY KEY,
                      nome_saga VARCHAR(100) NOT NULL UNIQUE,
                      ordem_cronologica INTEGER NOT NULL UNIQUE,
                      descricao_saga TEXT
);
