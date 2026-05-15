CREATE DATABASE bd_mini_mercado;

USE bd_mini_mercado;

CREATE TABLE Cliente(
	id INT PRIMARY KEY AUTO_INCREMENT,
	nome VARCHAR(60) NOT NULL,
	endereco VARCHAR(60),
	nascimento VARCHAR(12),
	rg VARCHAR(12),
	cpf VARCHAR(14)
)ENGINE=INNODB;

SELECT * from Cliente;

CREATE TABLE Produto(
	id INT PRIMARY KEY AUTO_INCREMENT,
	descricao VARCHAR(50),
	marca VARCHAR(30),
	fornecedor VARCHAR(30),
	validade VARCHAR(12),
	valor NUMERIC(6,2)
)ENGINE=INNODB;

CREATE TABLE Vendedor(
	id INT PRIMARY KEY AUTO_INCREMENT,
	nome VARCHAR(60) NOT NULL,
	endereco VARCHAR(60),
	nascimento VARCHAR(12),
	rg VARCHAR(12),
	cpf VARCHAR(14),
	salario DOUBLE
)ENGINE=INNODB;

CREATE TABLE Pedido(
	id INT PRIMARY KEY AUTO_INCREMENT,
	cod_produto INT,
	cod_vendedor INT,
	cod_cliente INT,
	valor NUMERIC(6, 2),
	Data VARCHAR(12),
	
	FOREIGN KEY (cod_produto) REFERENCES Produto(id)
	 ON UPDATE NO ACTION
	 ON DELETE NO ACTION,
	
	FOREIGN KEY (cod_vendedor) REFERENCES Vendedor(id)
	 ON UPDATE NO ACTION
	 ON DELETE NO ACTION,
	
	FOREIGN KEY (cod_cliente) REFERENCES Cliente(id)
	 ON UPDATE NO ACTION
	 ON DELETE NO ACTION
)ENGINE=INNODB;

CREATE TABLE Entregador(
	id INT PRIMARY KEY AUTO_INCREMENT,
	nome VARCHAR(60) NOT NULL,
	endereco VARCHAR(60),
	nascimento VARCHAR(12),
	rg VARCHAR(12),
	cpf VARCHAR(12)
)ENGINE=INNODB;

CREATE TABLE Entrega(
	id INT PRIMARY KEY AUTO_INCREMENT,
	cod_pedido int,
	cod_entregador INT,
	DATA VARCHAR(12),
	observacao VARCHAR(140),
	
	FOREIGN KEY (cod_pedido) REFERENCES Pedido(id)
	 ON UPDATE NO ACTION
	 ON DELETE NO ACTION,
	
	FOREIGN KEY (cod_entregador) REFERENCES Entregador(id)
	 ON UPDATE NO ACTION
	 ON DELETE NO ACTION
)ENGINE=INNODB;

SELECT * FROM cliente;
SELECT * FROM entrega;
SELECT * FROM entregador;
SELECT * from pedido;
SELECT * FROM produto;
SELECT * FROM vendedor;

SELECT b.id, a.nome, b.cod_entregador, b.cod_pedido FROM entregador a
JOIN entrega b ON (a.id = b.cod_entregador);

SELECT p.id, p.cod_produto, pr.descricao, p.cod_vendedor, v.nome, p.cod_cliente, c.nome  FROM pedido p
JOIN produto pr ON (pr.id = p.cod_produto)
JOIN vendedor v ON (v.id = p.cod_vendedor)
JOIN cliente c ON (c.id = p.cod_cliente);


INSERT INTO cliente (nome, endereco, nascimento, rg, cpf)
VALUES('Cliente2', 'Rua Cliente2', '11-11-1122', '91.123.345-4', '120.120.122-02');

INSERT INTO entregador(nome, endereco, nascimento, rg, cpf)
VALUES('Entregador1', 'Rua Entregador', '22-02-2022', '23.123.145-2', '120.120.102-02');

INSERT INTO produto(descricao, marca, fornecedor, validade, valor)
VALUES('Produto1', 'Marca1', 'Fornecedor1', '10-02-2024', 342.12);

INSERT INTO vendedor(nome, rg, cpf, salario, nascimento, endereco)
VALUES('Vendedor1', '23.123.145-3', '120.120.102-03', 12034.12, '12-12-2012', 'Rua Vendedor');

INSERT INTO pedido(cod_produto, cod_vendedor, cod_cliente, valor, DATA)
VALUES(1, 1, 1, 1234.22, '12-12-2012');

INSERT INTO entrega (cod_pedido, cod_entregador, DATA, observacao)
VALUES(1, 1, '22-02-2022', 'nenhuma');


SELECT descricao FROM tb_produto p
WHERE p.id IN(
	SELECT cod_produto FROM tb_pedido
	WHERE 
);

SELECT cod_produto FROM pedido
WHERE cod_produto = (
	SELECT id
	FROM Produto
	WHERE descricao = "Produto1"
);

/*SELECT codigo FROM pedido1
WHERE codigo = (
	SELECT id
	FROM tabela2
	WHERE campo = "escolhido"
);*/

/*SELECT cod_pedido FROM entrega WHERE cod_pedido = (SELECT id FROM pedido WHERE id = 1);

select cod_pedido from entrega where cod_pedido = (select id from pedido  ? = )*/