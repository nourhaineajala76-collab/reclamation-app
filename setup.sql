-- ══════════════════════════════════════════════════════════════
--  setup.sql — Créer la base de données et la table
--  Exécuter dans phpMyAdmin ou MySQL CLI
-- ══════════════════════════════════════════════════════════════

CREATE DATABASE IF NOT EXISTS reclamations_db
  CHARACTER SET utf8mb4
  COLLATE utf8mb4_unicode_ci;

USE reclamations_db;

CREATE TABLE IF NOT EXISTS reclamations (
  id             INT AUTO_INCREMENT PRIMARY KEY,
  nom            VARCHAR(100)  NOT NULL,
  email          VARCHAR(100)  NOT NULL,
  objet          VARCHAR(200)  NOT NULL,
  description    TEXT          NOT NULL,
  date_creation  TIMESTAMP     DEFAULT CURRENT_TIMESTAMP
);
