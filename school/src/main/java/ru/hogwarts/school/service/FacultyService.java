package ru.hogwarts.school.service;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import ru.hogwarts.school.model.Faculty;
import ru.hogwarts.school.repository.FacultyRepository;
import java.util.List;
import java.util.Comparator; // нужный нам импорт в дз 4.5 шаг3

@Service
public class FacultyService {
    private static final Logger log = LoggerFactory.getLogger(FacultyService.class);

    private final FacultyRepository facultyRepository;

    public FacultyService(FacultyRepository facultyRepository) {
        this.facultyRepository = facultyRepository;
    }

    public Faculty createFaculty(Faculty faculty) {
        log.info("Was invoked method createFaculty with name = {}", faculty.getName());
        log.debug("Faculty to create: {}", faculty);
        return facultyRepository.save(faculty);
    }

    public Faculty findFaculty(Long id) {
        log.info("Was invoked method findFaculty with id = {}", id);
        Faculty faculty = facultyRepository.findById(id).orElse(null);
        if (faculty == null) {
            log.warn("Faculty with id {} not found", id);
        }
        return faculty;
    }

    public Faculty updateFaculty(Faculty faculty) {
        log.info("Was invoked method updateFaculty for id = {}", faculty.getId());
        if (!facultyRepository.existsById(faculty.getId())) {
            log.warn("Faculty with id {} not found for update", faculty.getId());
            return null;
        }
        Faculty updated = facultyRepository.save(faculty);
        log.debug("Faculty updated: {}", updated);
        return updated;
    }

    public void deleteFaculty(Long id) {
        log.info("Was invoked method deleteFaculty with id = {}", id);
        facultyRepository.deleteById(id);
        log.debug("Faculty with id {} deleted", id);
    }

    public List<Faculty> getAllFaculties() {
        log.info("Was invoked method getAllFaculties");
        List<Faculty> faculties = facultyRepository.findAll();
        log.debug("Total faculties fetched: {}", faculties.size());
        return faculties;
    }
    //нужный нам метод в дз 4.5 шаг3
    public String getLongestFacultyName() {
        log.info("Was invoked method getLongestFacultyName");
        return facultyRepository.findAll().stream()
                .map(Faculty::getName)
                .max(Comparator.comparingInt(String::length))
                .orElse(null);
    }

}