CREATE TABLE ticket {
    id INT PRIMARY KEY UNIQUE NOT NULL,
    titulo TEXT NOT NULL,
    descricao TEXT NOT NULL,
    status TEXT NOT NULL,
    prioridade TEXT NOT NULL,
    created_at TIMESTAMP NOT NULL,
    updated_at TIMESTAMP,

    solicitante_id INT FOREIGN KEY NOT NULL,
    atendente_id INT FOREIGN KEY,
}