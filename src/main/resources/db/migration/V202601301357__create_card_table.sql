CREATE TABLE cards (
    id BIGINT NOT NULL AUTO_INCREMENT,
    column_id BIGINT NOT NULL,

    titulo VARCHAR(50) NOT NULL,
    descricao VARCHAR(120),

    data_criacao TIMESTAMP DEFAULT CURRENT_TIMESTAMP,

    bloqueado BOOLEAN NOT NULL DEFAULT FALSE,
    descricao_bloqueado VARCHAR(120),

    PRIMARY KEY (id),
    CONSTRAINT fk_card_column
        FOREIGN KEY (column_id) REFERENCES columns(id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8;