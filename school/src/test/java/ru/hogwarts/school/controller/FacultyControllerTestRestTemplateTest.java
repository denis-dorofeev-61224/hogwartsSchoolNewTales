package ru.hogwarts.school.controller;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.client.TestRestTemplate;
import org.springframework.boot.test.web.server.LocalServerPort;
import org.springframework.http.*;
import ru.hogwarts.school.model.Faculty;

import static org.assertj.core.api.Assertions.assertThat;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
public class FacultyControllerTestRestTemplateTest {

    @LocalServerPort
    private int port;

    @Autowired
    private TestRestTemplate restTemplate;

    @Test
    public void testGetFacultyById() {
        // Создаем факультет
        Faculty faculty = new Faculty(null, "Gryffindor", "Red");
        ResponseEntity<Faculty> postResponse = restTemplate.postForEntity(
                "http://localhost:" + port + "/faculty",
                faculty,
                Faculty.class
        );
        assertThat(postResponse.getStatusCode()).isEqualTo(HttpStatus.OK);

        // Получаем по ID
        Faculty created = postResponse.getBody();
        ResponseEntity<Faculty> getResponse = restTemplate.getForEntity(
                "http://localhost:" + port + "/faculty/" + created.getId(),
                Faculty.class
        );

        assertThat(getResponse.getStatusCode()).isEqualTo(HttpStatus.OK);
        assertThat(getResponse.getBody()).isNotNull();
        assertThat(getResponse.getBody().getName()).isEqualTo("Gryffindor");
    }

    @Test
    public void testCreateFaculty() {
        Faculty faculty = new Faculty(null, "Hufflepuff", "Yellow");

        ResponseEntity<Faculty> response = restTemplate.postForEntity(
                "http://localhost:" + port + "/faculty",
                faculty,
                Faculty.class
        );

        assertThat(response.getStatusCode()).isEqualTo(HttpStatus.OK);
        assertThat(response.getBody()).isNotNull();
        assertThat(response.getBody().getId()).isNotNull();
        assertThat(response.getBody().getName()).isEqualTo("Hufflepuff");
    }

    @Test
    public void testUpdateFaculty() {
        // Создаем
        Faculty faculty = new Faculty(null, "Ravenclaw", "Blue");
        ResponseEntity<Faculty> createResponse = restTemplate.postForEntity(
                "http://localhost:" + port + "/faculty",
                faculty,
                Faculty.class
        );
        Faculty created = createResponse.getBody();

        // Обновляем
        created.setColor("Dark Blue");

        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);
        HttpEntity<Faculty> request = new HttpEntity<>(created, headers);

        ResponseEntity<Faculty> updateResponse = restTemplate.exchange(
                "http://localhost:" + port + "/faculty/" + created.getId(),
                HttpMethod.PUT,
                request,
                Faculty.class
        );

        assertThat(updateResponse.getStatusCode()).isEqualTo(HttpStatus.OK);
        assertThat(updateResponse.getBody()).isNotNull();
        assertThat(updateResponse.getBody().getColor()).isEqualTo("Dark Blue");
    }

    @Test
    public void testDeleteFaculty() {
        // Создаем
        Faculty faculty = new Faculty(null, "Slytherin", "Green");
        ResponseEntity<Faculty> createResponse = restTemplate.postForEntity(
                "http://localhost:" + port + "/faculty",
                faculty,
                Faculty.class
        );
        Faculty created = createResponse.getBody();

        // Удаляем
        restTemplate.delete("http://localhost:" + port + "/faculty/" + created.getId());

        // Проверяем удаление
        ResponseEntity<Faculty> getResponse = restTemplate.getForEntity(
                "http://localhost:" + port + "/faculty/" + created.getId(),
                Faculty.class
        );

        assertThat(getResponse.getStatusCode()).isEqualTo(HttpStatus.NOT_FOUND);
    }

    @Test
    public void testGetAllFaculties() {
        ResponseEntity<Faculty[]> response = restTemplate.getForEntity(
                "http://localhost:" + port + "/faculty",
                Faculty[].class
        );

        assertThat(response.getStatusCode()).isEqualTo(HttpStatus.OK);
    }
}