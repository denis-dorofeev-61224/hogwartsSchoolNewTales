package ru.hogwarts.school.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import ru.hogwarts.school.model.Student;
import ru.hogwarts.school.service.StudentService;
import java.util.List;

@RestController
@RequestMapping("/student")
public class StudentController {

    private final StudentService studentService;

    public StudentController(StudentService studentService) {
        this.studentService = studentService;
    }

    @GetMapping("/{id}")
    public ResponseEntity<Student> getStudent(@PathVariable Long id) {
        Student student = studentService.findStudent(id);
        return student != null ? ResponseEntity.ok(student) : ResponseEntity.notFound().build();
    }

    @PostMapping
    public ResponseEntity<Student> createStudent(@RequestBody Student student) {
        Student created = studentService.createStudent(student);
        return ResponseEntity.ok(created);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Student> updateStudent(@PathVariable Long id, @RequestBody Student student) {
        student.setId(id);
        Student updated = studentService.updateStudent(student);
        return updated != null ? ResponseEntity.ok(updated) : ResponseEntity.notFound().build();
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteStudent(@PathVariable Long id) {
        studentService.deleteStudent(id);
        return ResponseEntity.ok().build();
    }

    @GetMapping
    public ResponseEntity<List<Student>> getAllStudents() {
        List<Student> students = studentService.getAllStudents();
        return ResponseEntity.ok(students);
    }
    // ---------- НОВЫЕ ЭНДПОЙНТЫ ДЛЯ @Query ЗАПРОСОВ ----------

    @GetMapping("/count")
    public ResponseEntity<Long> getStudentCount() {
        Long count = studentService.getStudentCount();
        return ResponseEntity.ok(count);
    }

    @GetMapping("/average-age")
    public ResponseEntity<Double> getAverageAge() {
        Double averageAge = studentService.getAverageAge();
        return ResponseEntity.ok(averageAge);
    }

    @GetMapping("/last-five")
    public ResponseEntity<List<Student>> getLastFiveStudents() {
        List<Student> students = studentService.getLastFiveStudents();
        return ResponseEntity.ok(students);
    }
    //добавляем нужный нам гетМэппинг
    @GetMapping("/names-starting-with-a")
    public ResponseEntity<List<String>> getStudentNamesStartingWithA() {
        List<String> names = studentService.getStudentsNamesStartingWithA();
        return ResponseEntity.ok(names);
    }
    //================================================================
    //нужный нам ГетМэппинг по шагу2 дз4.5
    @GetMapping("/average-age-stream")
    public ResponseEntity<Double> getAverageAgeStream() {
        double average = studentService.getAverageAgeStream();
        return ResponseEntity.ok(average);
    }
    //НОВЫЙ МЕТОД НАШ ПО ШАГУ 1
    // ========== Шаг 1: параллельный вывод имён ==========
    @GetMapping("/print-parallel")
    public ResponseEntity<String> printParallel() throws InterruptedException {
        List<Student> students = studentService.getAllStudents();
        if (students.size() < 6) {
            return ResponseEntity.badRequest().body("Нужно минимум 6 студентов, а сейчас: " + students.size());
        }

        // Основной поток (в котором выполняется метод контроллера)
        System.out.println(students.get(0).getName());
        System.out.println(students.get(1).getName());

        // Поток для 3-го и 4-го студентов
        Thread thread1 = new Thread(() -> {
            System.out.println(students.get(2).getName());
            System.out.println(students.get(3).getName());
        });

        // Поток для 5-го и 6-го студентов
        Thread thread2 = new Thread(() -> {
            System.out.println(students.get(4).getName());
            System.out.println(students.get(5).getName());
        });

        thread1.start();
        thread2.start();

        // Ждём завершения обоих потоков, чтобы вывод точно попал в консоль до отправки ответа
        thread1.join();
        thread2.join();

        return ResponseEntity.ok("Параллельный вывод завершён, проверьте консоль.");
    }

    //МЕТОДЫ ДЛЯ НАШЕГО ШАГА 2 ДЗ 4.6
    // ========== Шаг 2: синхронизированный вывод имён ==========
    // Синхронизированный метод для печати одного имени
    private synchronized void printName(String name) {
        System.out.println(name);
    }

    @GetMapping("/print-synchronized")
    public ResponseEntity<String> printSynchronized() throws InterruptedException {
        List<Student> students = studentService.getAllStudents();
        if (students.size() < 6) {
            return ResponseEntity.badRequest().body("Нужно минимум 6 студентов, а сейчас: " + students.size());
        }

        // Основной поток выводит первых двух
        printName(students.get(0).getName());
        printName(students.get(1).getName());

        // Поток для третьего и четвёртого
        Thread thread1 = new Thread(() -> {
            printName(students.get(2).getName());
            printName(students.get(3).getName());
        });

        // Поток для пятого и шестого
        Thread thread2 = new Thread(() -> {
            printName(students.get(4).getName());
            printName(students.get(5).getName());
        });

        thread1.start();
        thread2.start();

        // Ждём завершения потоков
        thread1.join();
        thread2.join();

        return ResponseEntity.ok("Синхронизированный вывод завершён, проверьте консоль.");
    }
}