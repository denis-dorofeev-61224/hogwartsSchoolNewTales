-- scripts422.sql - Создание таблиц для связи Человек-Машина

-- Таблица car (машины)
CREATE TABLE car (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    brand VARCHAR(255) NOT NULL,
    model VARCHAR(255) NOT NULL,
    price DECIMAL(10, 2)
);

-- Таблица person (люди)
CREATE TABLE person (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    name VARCHAR(255) NOT NULL,
    age INT,
    has_license BOOLEAN,
    car_id BIGINT,
    FOREIGN KEY (car_id) REFERENCES car(id)
);