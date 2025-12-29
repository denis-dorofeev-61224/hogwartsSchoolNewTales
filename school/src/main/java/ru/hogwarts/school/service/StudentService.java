package ru.hogwarts.school.service;

import org.springframework.stereotype.Service;
import ru.hogwarts.school.model.Student;
import ru.hogwarts.school.repository.StudentRepository;

import java.util.List;

@Service
public class StudentService {
    private final StudentRepository studentRepository;

    public StudentService(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
    }

    // Существующий метод
    public Student findStudent(Long id) {
        return studentRepository.findById(id).orElse(null);
    }

    // Существующий метод
    public Student createTestStudent() {
        Student student = new Student();
        student.setName("Harry Potter");
        student.setAge(17);
        student.setAdditionalSkills("Magic");
        return studentRepository.save(student);
    }

    // ---------- ДОБАВЛЯЕМ НОВЫЕ МЕТОДЫ ДЛЯ CRUD ----------

    // 1. Создать студента
    public Student createStudent(Student student) {
        return studentRepository.save(student);
    }

    // 2. Обновить студента
    public Student updateStudent(Student student) {
        // Проверяем, существует ли студент
        if (studentRepository.existsById(student.getId())) {
            return studentRepository.save(student);
        }
        return null; // если не найден
    }

    // 3. Удалить студента
    public void deleteStudent(Long id) {
        studentRepository.deleteById(id);
    }

    // 4. Получить всех студентов
    public List<Student> getAllStudents() {
        return studentRepository.findAll();
    }
    // -----------------------------------------------------
}