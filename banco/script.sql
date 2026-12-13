CREATE DATABASE IF NOT EXISTS loja_eletronicos
DEFAULT CHARACTER SET utf8mb4
DEFAULT COLLATE utf8mb4_unicode_ci;

CREATE USER IF NOT EXISTS 'loja_user'@'localhost' IDENTIFIED BY 'loja_senha_123';
GRANT ALL PRIVILEGES ON loja_eletronicos.* TO 'loja_user'@'localhost';
FLUSH PRIVILEGES;

USE loja_eletronicos;

CREATE TABLE pessoa (
id INT AUTO_INCREMENT PRIMARY KEY,
nome VARCHAR(120) NOT NULL,
telefone VARCHAR(30) NOT NULL,
tipo ENUM('CLIENTE', 'VENDEDOR') NOT NULL,
cpf_documento VARCHAR(20) UNIQUE,
matricula_vendedor VARCHAR(30) UNIQUE,
comissao_percentual DECIMAL(5,2)
);

CREATE TABLE produto (
id INT AUTO_INCREMENT PRIMARY KEY,
nome VARCHAR(120) NOT NULL,
categoria VARCHAR(60) NOT NULL,
preco DECIMAL(10,2) NOT NULL,
situacao ENUM('DISPONIVEL', 'VENDIDO') NOT NULL DEFAULT 'DISPONIVEL'
);

CREATE TABLE venda (
id INT AUTO_INCREMENT PRIMARY KEY,
id_produto INT NOT NULL,
id_cliente INT NOT NULL,
id_vendedor INT NOT NULL,
data_venda DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
data_encerramento DATETIME NULL,
status_operacao ENUM('ATIVA', 'ENCERRADA') NOT NULL DEFAULT 'ATIVA',
valor_total DECIMAL(10,2) NOT NULL,
CONSTRAINT fk_venda_produto FOREIGN KEY (id_produto) REFERENCES produto(id),
CONSTRAINT fk_venda_cliente FOREIGN KEY (id_cliente) REFERENCES pessoa(id),
CONSTRAINT fk_venda_vendedor FOREIGN KEY (id_vendedor) REFERENCES pessoa(id)
);

INSERT INTO pessoa (nome, telefone, tipo, cpf_documento, matricula_vendedor, comissao_percentual) VALUES
('Lucas Almeida', '(46) 99901-1001', 'CLIENTE', '111.222.333-44', NULL, NULL),
('Mariana Costa', '(46) 99902-2002', 'CLIENTE', '555.666.777-88', NULL, NULL),
('Rafael Souza', '(46) 99903-3003', 'VENDEDOR', '999.888.777-66', 'VND-01', 5.00);

INSERT INTO produto (nome, categoria, preco, situacao) VALUES
('Notebook Ryzen 5 16GB', 'Notebook', 3499.00, 'DISPONIVEL'),
('Monitor Gamer 24 180Hz', 'Monitor', 1199.00, 'DISPONIVEL'),
('Teclado Mecanico 75%', 'Periferico', 289.90, 'DISPONIVEL');

INSERT INTO venda (id_produto, id_cliente, id_vendedor, data_venda, status_operacao, valor_total) VALUES
(2, 1, 3, '2026-12-12 10:00:00', 'ATIVA', 1199.00);

UPDATE produto SET situacao = 'VENDIDO' WHERE id = 2;
