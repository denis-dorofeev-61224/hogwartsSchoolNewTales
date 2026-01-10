package ru.hogwarts.school.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;  // <-- ЭТОТ ИМПОРТ ДОБАВИТЬ
import ru.hogwarts.school.model.Student;
import java.util.List;  // <-- ЭТОТ ИМПОРТ ДОБАВИТЬ

public interface StudentRepository extends JpaRepository<Student, Long> {

    // 1. Количество всех студентов
    @Query("SELECT COUNT(s) FROM Student s")
    Long countAllStudents();

    // 2. Средний возраст студентов
    @Query("SELECT AVG(s.age) FROM Student s")
    Double findAverageAge();

    // 3. Пять последних студентов (native SQL с LIMIT)
    @Query(value = "SELECT * FROM student ORDER BY id DESC LIMIT 5",
            nativeQuery = true)
    List<Student> findLastFiveStudents();
}