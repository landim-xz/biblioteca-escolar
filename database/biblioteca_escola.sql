-- Projeto acadêmico de Banco de Dados
-- Autores: Gabriel Landim e Arthur de Oliveira

CREATE DATABASE biblioteca_escola;

USE biblioteca_escola;

-- 1. CRIAÇÃO DO ESQUEMA DO BANCO DE DADOS

CREATE TABLE Alunos (
    id_aluno INT AUTO_INCREMENT PRIMARY KEY,
    nome VARCHAR(100) NOT NULL,
    matricula VARCHAR(20) UNIQUE NOT NULL,
    turma VARCHAR(50) NOT NULL,
    email VARCHAR(100) UNIQUE,
    data_cadastro DATE DEFAULT CURRENT_DATE
);

CREATE TABLE Acervo (
    id_item INT AUTO_INCREMENT PRIMARY KEY,
    tipo_item ENUM('Livro', 'Revista', 'Jornal') NOT NULL,
    titulo VARCHAR(200) NOT NULL,
    autor_editora VARCHAR(100) NOT NULL,
    genero VARCHAR(50),
    ano_publicacao INT,
    quantidade_paginas INT,
    quantidade_total INT NOT NULL,
    quantidade_disponivel INT NOT NULL,
    codigo_identificador VARCHAR(20) UNIQUE
);

CREATE TABLE Emprestimos (
    id_emprestimo INT AUTO_INCREMENT PRIMARY KEY,
    id_aluno INT NOT NULL,
    id_item INT NOT NULL,
    data_emprestimo DATE NOT NULL,
    data_devolucao_prevista DATE NOT NULL,
    data_devolucao_real DATE,
    status_emprestimo ENUM('Ativo', 'Devolvido', 'Atrasado', 'Extraviado') DEFAULT 'Ativo',
    FOREIGN KEY (id_aluno) REFERENCES Alunos(id_aluno) ON DELETE CASCADE,
    FOREIGN KEY (id_item) REFERENCES Acervo(id_item) ON DELETE CASCADE
);

CREATE TABLE Ocorrencias (
    id_ocorrencia INT AUTO_INCREMENT PRIMARY KEY,
    id_emprestimo INT NOT NULL,
    tipo ENUM('Atraso', 'Dano Leve', 'Dano Grave', 'Perda do Item') NOT NULL,
    descricao TEXT,
    valor_multa DECIMAL(10, 2) NOT NULL DEFAULT 0.00,
    status_pagamento ENUM('Pendente', 'Pago', 'Isento') DEFAULT 'Pendente',
    data_registro DATE DEFAULT CURRENT_DATE,
    FOREIGN KEY (id_emprestimo) REFERENCES Emprestimos(id_emprestimo) ON DELETE CASCADE
);

-- 2. CREATE - INSERINDO DADOS (DML)

-- Cadastrando alunos
INSERT INTO Alunos (nome, matricula, turma, email) VALUES 
('Aluno Exemplo 1', '20260001', '2º Período - DS', 'aluno1.exemplo@email.com'),
('Aluno Exemplo 2', '20260002', '2º Período - DS', 'aluno2.exemplo@email.com'),
('Aluno Exemplo 3', '20260003', '2º Período - DS', 'aluno3.exemplo@email.com');

-- Cadastrando Acervo (Livros, Revistas e Jornais)
INSERT INTO Acervo (tipo_item, titulo, autor_editora, genero, ano_publicacao, quantidade_paginas, quantidade_total, quantidade_disponivel, codigo_identificador) VALUES 
('Livro', 'Lógica de Programação e Algoritmos', 'Edgard Peres', 'Tecnologia', 2020, 320, 5, 5, '978-85-1234'),
('Livro', 'Clean Code', 'Robert C. Martin', 'Engenharia de Software', 2008, 464, 3, 3, '978-85-5678'),
('Livro', 'Dom Casmurro', 'Machado de Assis', 'Literatura Brasileira', 1899, 256, 10, 10, '978-85-9101'),
('Revista', 'Mundo Estranho - Edição 200', 'Editora Abril', 'Curiosidades', 2018, 64, 4, 4, 'ISSN-1234-5678'),
('Revista', 'Wired Brasil', 'Edições Globo', 'Tecnologia', 2023, 82, 2, 2, 'ISSN-8765-4321'),
('Jornal', 'Folha de S.Paulo - Edição de Domingo', 'Grupo Folha', 'Notícias', 2023, 40, 5, 5, 'JRN-2023-10-01');

-- Registrando um empréstimo (Aluno Gabriel pegando o livro Clean Code)
INSERT INTO Emprestimos (id_aluno, id_item, data_emprestimo, data_devolucao_prevista) 
VALUES (1, 2, CURRENT_DATE, DATE_ADD(CURRENT_DATE, INTERVAL 7 DAY));

-- Atualizando o estoque do item emprestado
UPDATE Acervo SET quantidade_disponivel = quantidade_disponivel - 1 WHERE id_item = 2;

-- 3. READ - CONSULTANDO DADOS E SISTEMA DE BUSCA

-- SISTEMA DE BUSCA: Por Título, Autor/Editora ou Gênero
-- Organizado pela quantidade de páginas
SELECT 
    tipo_item, 
    titulo, 
    autor_editora, 
    genero, 
    quantidade_paginas, 
    quantidade_disponivel 
FROM Acervo
WHERE 
    titulo LIKE '%Tecnologia%' OR 
    autor_editora LIKE '%Tecnologia%' OR 
    genero LIKE '%Tecnologia%'
ORDER BY quantidade_paginas ASC;

-- Buscar itens de um autor/editora específico e organizar do maior para o menor (páginas)
SELECT * FROM Acervo 
WHERE autor_editora LIKE '%Machado de Assis%'
ORDER BY quantidade_paginas DESC;

-- Listar todos os empréstimos ativos com nomes dos alunos e títulos dos itens
SELECT 
    e.id_emprestimo, 
    a.nome AS aluno, 
    ac.tipo_item,
    ac.titulo AS item_acervo, 
    e.data_emprestimo, 
    e.data_devolucao_prevista 
FROM Emprestimos e
JOIN Alunos a ON e.id_aluno = a.id_aluno
JOIN Acervo ac ON e.id_item = ac.id_item
WHERE e.status_emprestimo = 'Ativo';

-- Verificar alunos que possuem pendências
SELECT 
    a.nome, 
    a.matricula, 
    o.tipo, 
    o.valor_multa, 
    o.descricao
FROM Ocorrencias o
JOIN Emprestimos e ON o.id_emprestimo = e.id_emprestimo
JOIN Alunos a ON e.id_aluno = a.id_aluno
WHERE o.status_pagamento = 'Pendente';

-- 4. UPDATE - ATUALIZANDO DADOS E REGISTRANDO MULTAS/DANOS

-- Cenário: O aluno devolveu o item com atraso e com a capa rasgada (Dano Leve)
-- Atualizar o status do empréstimo para devolvido com a data atual
UPDATE Emprestimos 
SET data_devolucao_real = CURRENT_DATE, status_emprestimo = 'Devolvido' 
WHERE id_emprestimo = 1;

-- Devolver o item ao estoque
UPDATE Acervo 
SET quantidade_disponivel = quantidade_disponivel + 1 
WHERE id_item = (SELECT id_item FROM Emprestimos WHERE id_emprestimo = 1);

-- Registrar a ocorrência de dano no sistema com uma multa de R$ 15,00
INSERT INTO Ocorrencias (id_emprestimo, tipo, descricao, valor_multa) 
VALUES (1, 'Dano Leve', 'Item devolvido com a contracapa rasgada e marcas de líquido.', 15.00);

-- Pagamento da multa pelo aluno
UPDATE Ocorrencias 
SET status_pagamento = 'Pago' 
WHERE id_ocorrencia = 1;

-- 5. DELETE

DELETE FROM Alunos WHERE id_aluno = 3;

DELETE FROM Acervo WHERE id_item = 3;