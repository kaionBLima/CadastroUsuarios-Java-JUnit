CREATE DATABASE sistema_testes;
USE sistema_testes;

CREATE TABLE usuarios (
    id INT AUTO_INCREMENT PRIMARY KEY,
    nome VARCHAR(100) NOT NULL,
    email VARCHAR(100) NOT NULL UNIQUE -- O UNIQUE é vital para testes de falha
);

