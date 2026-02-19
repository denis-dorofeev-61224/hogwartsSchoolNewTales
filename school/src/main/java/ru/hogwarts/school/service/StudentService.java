package ru.hogwarts.school.service;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import ru.hogwarts.school.model.Student;
import ru.hogwarts.school.repository.StudentRepository;
import java.util.List;
import java.util.stream.Collectors;  // добавили нужный нам импорт


@Service
public class StudentService {
    private static final Logger log = LoggerFactory.getLogger(StudentService.class);

    private final StudentRepository studentRepository;

    public StudentService(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
    }

    public Student findStudent(Long id) {
        log.info("Was invoked method findStudent with id = {}", id);
        Student student = studentRepository.findById(id).orElse(null);
        if (student == null) {
            log.warn("Student with id {} not found", id);
        }
        return student;
    }

    public Student createTestStudent() {
        log.info("Was invoked method createTestStudent");
        Student student = new Student();
        student.setName("Harry Potter");
        student.setAge(17);
        student.setAdditionalSkills("Magic");
        log.debug("Test student created: {}", student);
        return studentRepository.save(student);
    }

    public Student createStudent(Student student) {
        log.info("Was invoked method createStudent with name = {}", student.getName());
        log.debug("Student to create: {}", student);
        return studentRepository.save(student);
    }

    public Student updateStudent(Student student) {
        log.info("Was invoked method updateStudent for id = {}", student.getId());
        if (!studentRepository.existsById(student.getId())) {
            log.warn("Student with id {} not found for update", student.getId());
            return null;
        }
        Student updated = studentRepository.save(student);
        log.debug("Student updated: {}", updated);
        return updated;
    }

    public void deleteStudent(Long id) {
        log.info("Was invoked method deleteStudent with id = {}", id);
        studentRepository.deleteById(id);
        log.debug("Student with id {} deleted", id);
    }

    public List<Student> getAllStudents() {
        log.info("Was invoked method getAllStudents");
        List<Student> students = studentRepository.findAll();
        log.debug("Total students fetched: {}", students.size());
        return students;
    }

    public Long getStudentCount() {
        log.info("Was invoked method getStudentCount");
        Long count = studentRepository.countAllStudents();
        log.debug("Total students count: {}", count);
        return count;
    }

    public Double getAverageAge() {
        log.info("Was invoked method getAverageAge");
        Double avg = studentRepository.findAverageAge();
        log.debug("Average age of students: {}", avg);
        return avg;
    }

    public List<Student> getLastFiveStudents() {
        log.info("Was invoked method getLastFiveStudents");
        List<Student> lastFive = studentRepository.findLastFiveStudents();
        log.debug("Last five students: {}", lastFive);
        return lastFive;
    }
    // добавили нужный нам метод
    public List<String> getStudentsNamesStartingWithA() {
        log.info("Was invoked method getStudentsNamesStartingWithA");
        List<Student> students = studentRepository.findAll(); // используем findAll() репозитория
        return students.stream()
                .map(Student::getName)
                .filter(name -> name.startsWith("А")) // кириллическая А
                .map(String::toUpperCase)
                .sorted()
                .collect(Collectors.toList());
    }
    // метод по шагу 2 дз4.5
    public double getAverageAgeStream() {
        log.info("Was invoked method getAverageAgeStream");
        return studentRepository.findAll().stream()
                .mapToInt(Student::getAge)
                .average()
                .orElse(0.0);
    }
}