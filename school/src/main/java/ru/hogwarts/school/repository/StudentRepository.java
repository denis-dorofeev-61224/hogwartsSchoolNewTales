package ru.hogwarts.school.repository;
import org.springframework.data.jpa.repository.JpaRepository;
import ru.hogwarts.school.model.Student;

public interface StudentRepository extends JpaRepository<Student, Long> {
    // JpaRepository уже дает нам методы: save(), findById(), findAll(), deleteById() и т.д.
}