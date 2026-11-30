CREATE TABLE patente (
                         id_patente UUID PRIMARY KEY,
                         nome_patente VARCHAR(100) NOT NULL UNIQUE,
                         nivel_hierarquico INTEGER NOT NULL,
                         exercito_divindade VARCHAR(100) NOT NULL
);
