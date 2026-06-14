-- ============================================================
--  AGENDA TELEFÔNICA — Dump do Banco de Dados
--  SGBD : MySQL 8.x  (compatível com MySQL 5.7+)
-- ============================================================

-- 1. Cria o banco (caso ainda não exista) e o seleciona
CREATE DATABASE IF NOT EXISTS agenda_telefonica
    CHARACTER SET utf8mb4
    COLLATE utf8mb4_unicode_ci;

USE agenda_telefonica;

-- 2. Remove a tabela se já existir (útil para reimportação limpa)
DROP TABLE IF EXISTS contatos;

-- 3. Cria a tabela principal de contatos
CREATE TABLE contatos (
    id         INT          NOT NULL AUTO_INCREMENT,
    nome       VARCHAR(100) NOT NULL,
    telefone   VARCHAR(20)  NOT NULL,
    email      VARCHAR(100) NOT NULL,
    criado_em  TIMESTAMP    NOT NULL DEFAULT CURRENT_TIMESTAMP,
    PRIMARY KEY (id),
    UNIQUE KEY uq_nome (nome)          -- impede duplicidade de nomes
) ENGINE=InnoDB
  DEFAULT CHARSET=utf8mb4
  COLLATE=utf8mb4_unicode_ci;

-- 4. Popula a tabela com dados de exemplo (para demonstração do CRUD)
INSERT INTO contatos (nome, telefone, email) VALUES
  ('Ana Lima',       '(11) 91234-5678', 'ana.lima@email.com'),
  ('Bruno Souza',    '(21) 98765-4321', 'bruno.souza@email.com'),
  ('Carla Mendes',   '(31) 97654-3210', 'carla.mendes@email.com'),
  ('Diego Ferreira', '(41) 96543-2109', 'diego.ferreira@email.com'),
  ('Elisa Costa',    '(51) 95432-1098', 'elisa.costa@email.com'),
  ('Felipe Ramos',   '(61) 94321-0987', 'felipe.ramos@email.com'),
  ('Gabriela Nunes', '(71) 93210-9876', 'gabriela.nunes@email.com'),
  ('Henrique Alves', '(81) 92109-8765', 'henrique.alves@email.com'),
  ('Isabela Castro', '(91) 91098-7654', 'isabela.castro@email.com'),
  ('João Pereira',   '(11) 90987-6543', 'joao.pereira@email.com');

-- 5. Verificação final
SELECT 'Banco criado e populado com sucesso!' AS status;
SELECT COUNT(*) AS total_contatos FROM contatos;
