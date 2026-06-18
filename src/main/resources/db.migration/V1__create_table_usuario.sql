CREATE TABLE usuario {
    id INT PRIMARY KEY UNIQUE NOT NULL,
    email TEXT UNIQUE NOT NULL,
    password TEXT NOT NULL,
    active BOOLEAN NOT NULL,
    role TEXT NOT NULL,
    created_at TIMESTAMP NOT NULL,
}