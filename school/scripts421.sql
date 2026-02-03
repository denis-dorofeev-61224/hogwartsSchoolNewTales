-- scripts421.sql - Ограничения для таблиц Student и Faculty

-- 1. Возраст студента не может быть меньше 16 лет
ALTER TABLE student ADD CONSTRAINT age_check CHECK (age >= 16);

-- 2. При создании студента без возраста → 20 лет
ALTER TABLE student ALTER COLUMN age SET DEFAULT 20;

-- 3. Пара "название-цвет факультета" должна быть уникальной
ALTER TABLE faculty ADD CONSTRAINT unique_faculty_name_color UNIQUE (name, color);