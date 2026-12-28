CREATE TABLE organizacao (
                             id        BIGINT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
                             nome      VARCHAR(120) NOT NULL,
                             criada_em TIMESTAMPTZ  NOT NULL
);

CREATE TABLE usuario (
                         id             BIGINT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
                         organizacao_id BIGINT       NOT NULL REFERENCES organizacao (id),
                         nome           VARCHAR(120) NOT NULL,
                         email          VARCHAR(160) NOT NULL UNIQUE,
                         senha_hash     VARCHAR(100) NOT NULL
);
