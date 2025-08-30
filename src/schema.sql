-- Tabela para os tipos de pão
CREATE TABLE pao (
                     id SERIAL PRIMARY KEY,
                     nome VARCHAR(255) NOT NULL,
                     descricao TEXT,
                     tempo_preparo_minutos INT NOT NULL,
                     cor_hex VARCHAR(7)
);

-- Tabela para as fornadas de pão
CREATE TABLE fornada (
                         id SERIAL PRIMARY KEY,
                         id_pao INT NOT NULL,
                         momento_inicio TIMESTAMP NOT NULL,
                         FOREIGN KEY (id_pao) REFERENCES pao (id)
);