-- scripts423.sql - JOIN-запросы для студентов и факультетов

-- 1. Получить информацию обо всех студентах (имя и возраст)
--    вместе с названиями факультетов
SELECT
    s.name AS student_name,
    s.age AS student_age,
    f.name AS faculty_name
FROM student s
LEFT JOIN faculty f ON s.faculty_id = f.id;

-- 2. Получить только тех студентов, у которых есть аватарки
SELECT DISTINCT
    s.name AS student_name,
    s.age AS student_age
FROM student s
INNER JOIN avatar a ON s.id = a.student_id;