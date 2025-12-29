package ru.hogwarts.school.service;

import org.springframework.stereotype.Service;
import ru.hogwarts.school.model.Student;
import ru.hogwarts.school.repository.StudentRepository;

@Service
public class StudentService {
    private final StudentRepository studentRepository;

    public StudentService(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
    }

    // Нужен только для поиска студента по ID (чтобы привязать аватар)
    public Student findStudent(Long id) {
        return studentRepository.findById(id).orElse(null);
    }

    // Дополнительно: метод для создания тестового студента
    public Student createTestStudent() {
        Student student = new Student();
        student.setName("Harry Potter");
        student.setAge(17);
        student.setAdditionalSkills("Magic");
        return studentRepository.save(student);
    }
}