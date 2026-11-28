CREATE DATABASE IF NOT EXISTS banco;
USE banco;

DROP TABLE IF EXISTS contratos;
DROP TABLE IF EXISTS alocacao;
DROP TABLE IF EXISTS equipamentobetoneira;
DROP TABLE IF EXISTS equipamentofuradeira;
DROP TABLE IF EXISTS equipamentos;
DROP TABLE IF EXISTS empreiteiros;
DROP TABLE IF EXISTS obras;

CREATE TABLE `empreiteiros` (
  `Nome` varchar(100) NOT NULL,
  `Telefone` varchar(20) NOT NULL,
  `Email` varchar(100) NOT NULL,
  `Endereco` varchar(200) NOT NULL,
  `Porte` int NOT NULL,
  `Segurado` bit(1) NOT NULL,
  PRIMARY KEY (`Nome`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;

CREATE TABLE `equipamentos` (
  `Nome` varchar(100) NOT NULL,
  `Valor` double NOT NULL,
  `Peso` double NOT NULL,
  `Status` int NOT NULL,
  `Eletrico` bit(1) NOT NULL,
  PRIMARY KEY (`Nome`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;

CREATE TABLE `equipamentobetoneira` (
  `Capacidade` double NOT NULL,
  `Voltagem` varchar(20) NOT NULL,
  `TipoBetoneira` int NOT NULL,
  `Nome` varchar(100) NOT NULL,
  KEY `Nome` (`Nome`),
  CONSTRAINT `equipamentobetoneira_ibfk_1` FOREIGN KEY (`Nome`)
    REFERENCES `equipamentos` (`Nome`) ON DELETE CASCADE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;

CREATE TABLE `equipamentofuradeira` (
  `Perfuracao` int NOT NULL,
  `Aplicacao` varchar(100) NOT NULL,
  `Nome` varchar(100) NOT NULL,
  KEY `Nome` (`Nome`),
  CONSTRAINT `equipamentofuradeira_ibfk_1` FOREIGN KEY (`Nome`)
    REFERENCES `equipamentos` (`Nome`) ON DELETE CASCADE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;

CREATE TABLE `obras` (
  `id_obra` int NOT NULL AUTO_INCREMENT,
  `nome` varchar(100) NOT NULL,
  `duracao` int NOT NULL,
  PRIMARY KEY (`id_obra`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;

CREATE TABLE `alocacao` (
  `sequencial` int NOT NULL AUTO_INCREMENT,
  `id_obra` int NOT NULL,
  `nome_equipamento` varchar(100) NOT NULL,
  PRIMARY KEY (`sequencial`),
  KEY `id_obra` (`id_obra`),
  KEY `nome_equipamento` (`nome_equipamento`),
  CONSTRAINT `alocacao_ibfk_1` FOREIGN KEY (`id_obra`)
    REFERENCES `obras` (`id_obra`) ON DELETE CASCADE,
  CONSTRAINT `alocacao_ibfk_2` FOREIGN KEY (`nome_equipamento`)
    REFERENCES `equipamentos` (`Nome`) ON DELETE CASCADE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;

CREATE TABLE `contratos` (
  `Sequencial` int NOT NULL AUTO_INCREMENT,
  `EmpreiteiroId` varchar(100) NOT NULL,
  `ObraId` int NOT NULL,
  `NívelExigência` int NOT NULL,
  `TipoContrato` int NOT NULL,
  `DataAssinatura` timestamp NOT NULL,
  PRIMARY KEY (`Sequencial`),
  KEY `EmpreiteiroId` (`EmpreiteiroId`),
  KEY `ObraId` (`ObraId`),
  CONSTRAINT `contratos_ibfk_1` FOREIGN KEY (`EmpreiteiroId`)
    REFERENCES `empreiteiros` (`Nome`),
  CONSTRAINT `contratos_ibfk_2` FOREIGN KEY (`ObraId`)
    REFERENCES `obras` (`id_obra`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
