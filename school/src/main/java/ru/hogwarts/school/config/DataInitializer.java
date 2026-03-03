package ru.hogwarts.school.config;

import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;
import ru.hogwarts.school.model.Student;
import ru.hogwarts.school.repository.StudentRepository;

import java.util.List;

@Component
public class DataInitializer implements CommandLineRunner {

    private final StudentRepository studentRepository;

    public DataInitializer(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
    }

    @Override
    public void run(String... args) throws Exception {
        // Проверяем, есть ли уже студенты в БД
        if (studentRepository.count() == 0) {
            List<Student> students = List.of(
                    new Student(null, "Анна Ахмадуллина", 17, null, null),
                    new Student(null, "Денис Дорофеев", 17, null, null),
                    new Student(null, "Давид Давидян", 17, null, null),
                    new Student(null, "Петр Иванов", 17, null, null),
                    new Student(null, "Полина Ильина", 16, null, null),
                    new Student(null, "Регина Данилевская", 17, null, null)
            );
            studentRepository.saveAll(students);
            System.out.println("Тестовые студенты добавлены.");
        } else {
            System.out.println("Студенты уже есть в БД, пропускаем инициализацию.");
        }
    }
}