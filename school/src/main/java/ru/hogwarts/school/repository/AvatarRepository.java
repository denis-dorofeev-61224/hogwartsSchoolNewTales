package ru.hogwarts.school.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import ru.hogwarts.school.model.Avatar;
import java.util.Optional;
import org.springframework.data.domain.Page;   // <-- ДОБАВЛЯЕМ ПОДДЕРЖКУ
import org.springframework.data.domain.Pageable;  // <-- ПАГИНАЦИИ

public interface AvatarRepository extends JpaRepository<Avatar, Long> {
    // Нам нужен метод для поиска аватара по studentId
    Optional<Avatar> findByStudentId(Long studentId);

    // Метод для пагинации (Spring Data JPA предоставит реализацию автоматически)
    Page<Avatar> findAll(Pageable pageable);
}