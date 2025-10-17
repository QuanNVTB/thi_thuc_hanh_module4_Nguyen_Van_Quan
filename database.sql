CREATE DATABASE auction_db CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
USE auction_db;

CREATE TABLE category (
  cid BIGINT AUTO_INCREMENT PRIMARY KEY,
  name VARCHAR(255) NOT NULL
);

CREATE TABLE product (
  id BIGINT AUTO_INCREMENT PRIMARY KEY,
  name VARCHAR(255) NOT NULL,
  price BIGINT NOT NULL,
  status VARCHAR(50) NOT NULL,
  category_id BIGINT,
  CONSTRAINT fk_prod_cat FOREIGN KEY (category_id) REFERENCES category(cid)
);

CREATE TABLE category (
  cid BIGINT AUTO_INCREMENT PRIMARY KEY,
  name VARCHAR(255) NOT NULL
);

CREATE TABLE product (
  id BIGINT AUTO_INCREMENT PRIMARY KEY,
  name VARCHAR(255) NOT NULL,
  price BIGINT NOT NULL,
  status VARCHAR(50) NOT NULL,
  category_id BIGINT,
  CONSTRAINT fk_prod_cat FOREIGN KEY (category_id) REFERENCES category(cid)
);

INSERT INTO category (name) VALUES ('Điện thoại');
INSERT INTO category (name) VALUES ('Tivi');
INSERT INTO category (name) VALUES ('Tủ lạnh');
