package ru.hogwarts.school.controller;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.client.TestRestTemplate;
import org.springframework.boot.test.web.server.LocalServerPort;
import org.springframework.http.*;
import ru.hogwarts.school.model.Student;

import static org.assertj.core.api.Assertions.assertThat;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
public class StudentControllerTestRestTemplateTest {

    @LocalServerPort
    private int port;

    @Autowired
    private TestRestTemplate restTemplate;

    @Test
    public void testGetStudentById() {
        // Сначала создаем студента
        Student student = new Student(null, "Harry Potter", 17, "Magic");
        ResponseEntity<Student> postResponse = restTemplate.postForEntity(
                "http://localhost:" + port + "/student",
                student,
                Student.class
        );
        assertThat(postResponse.getStatusCode()).isEqualTo(HttpStatus.OK);

        // Теперь получаем его по ID
        Student createdStudent = postResponse.getBody();
        ResponseEntity<Student> getResponse = restTemplate.getForEntity(
                "http://localhost:" + port + "/student/" + createdStudent.getId(),
                Student.class
        );

        assertThat(getResponse.getStatusCode()).isEqualTo(HttpStatus.OK);
        assertThat(getResponse.getBody()).isNotNull();
        assertThat(getResponse.getBody().getName()).isEqualTo("Harry Potter");
    }

    @Test
    public void testCreateStudent() {
        Student student = new Student(null, "Hermione Granger", 17, "Smart");

        ResponseEntity<Student> response = restTemplate.postForEntity(
                "http://localhost:" + port + "/student",
                student,
                Student.class
        );

        assertThat(response.getStatusCode()).isEqualTo(HttpStatus.OK);
        assertThat(response.getBody()).isNotNull();
        assertThat(response.getBody().getId()).isNotNull();
        assertThat(response.getBody().getName()).isEqualTo("Hermione Granger");
    }

    @Test
    public void testUpdateStudent() {
        // Создаем студента
        Student student = new Student(null, "Ron Weasley", 17, "Loyal");
        ResponseEntity<Student> createResponse = restTemplate.postForEntity(
                "http://localhost:" + port + "/student",
                student,
                Student.class
        );
        Student created = createResponse.getBody();

        // Обновляем
        created.setAge(18);
        created.setAdditionalSkills("Chess");

        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);
        HttpEntity<Student> request = new HttpEntity<>(created, headers);

        ResponseEntity<Student> updateResponse = restTemplate.exchange(
                "http://localhost:" + port + "/student/" + created.getId(),
                HttpMethod.PUT,
                request,
                Student.class
        );

        assertThat(updateResponse.getStatusCode()).isEqualTo(HttpStatus.OK);
        assertThat(updateResponse.getBody()).isNotNull();
        assertThat(updateResponse.getBody().getAge()).isEqualTo(18);
        assertThat(updateResponse.getBody().getAdditionalSkills()).isEqualTo("Chess");
    }

    @Test
    public void testDeleteStudent() {
        // Создаем студента
        Student student = new Student(null, "Draco Malfoy", 17, "Slytherin");
        ResponseEntity<Student> createResponse = restTemplate.postForEntity(
                "http://localhost:" + port + "/student",
                student,
                Student.class
        );
        Student created = createResponse.getBody();

        // Удаляем
        restTemplate.delete("http://localhost:" + port + "/student/" + created.getId());

        // Проверяем, что удален
        ResponseEntity<Student> getResponse = restTemplate.getForEntity(
                "http://localhost:" + port + "/student/" + created.getId(),
                Student.class
        );

        assertThat(getResponse.getStatusCode()).isEqualTo(HttpStatus.NOT_FOUND);
    }

    @Test
    public void testGetAllStudents() {
        // Очищаем БД от предыдущих тестов
        ResponseEntity<Student[]> response = restTemplate.getForEntity(
                "http://localhost:" + port + "/student",
                Student[].class
        );

        // Просто проверяем, что эндпоинт работает
        assertThat(response.getStatusCode()).isEqualTo(HttpStatus.OK);
    }
}