package ru.hogwarts.school.service;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;
import ru.hogwarts.school.model.Avatar;
import ru.hogwarts.school.model.Student;
import ru.hogwarts.school.repository.AvatarRepository;
import ru.hogwarts.school.repository.StudentRepository;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

@Service
public class AvatarService {
    private final AvatarRepository avatarRepository;
    private final StudentRepository studentRepository;
    private final String uploadPath = "./uploads/";

    public AvatarService(AvatarRepository avatarRepository,
                         StudentRepository studentRepository) {
        this.avatarRepository = avatarRepository;
        this.studentRepository = studentRepository;
    }

    // Метод 1: Загрузка аватарки (сохраняет и в БД, и на диск)
    public Avatar uploadAvatar(Long studentId, MultipartFile file) throws IOException {
        // Находим студента
        Student student = studentRepository.findById(studentId)
                .orElseThrow(() -> new RuntimeException("Student not found"));

        // Создаем папку для загрузок, если ее нет
        Files.createDirectories(Path.of(uploadPath));

        // Генерируем имя файла: studentId_originalName.jpg
        String fileName = studentId + "_" + file.getOriginalFilename();
        Path filePath = Path.of(uploadPath + fileName);

        // Сохраняем файл на диск
        Files.write(filePath, file.getBytes());

        // Создаем объект Avatar
        Avatar avatar = new Avatar();
        avatar.setStudent(student);
        avatar.setFilePath(filePath.toString());
        avatar.setFileSize(file.getSize());
        avatar.setMediaType(file.getContentType());
        avatar.setData(file.getBytes()); // сохраняем данные и в БД

        // Сохраняем в БД
        return avatarRepository.save(avatar);
    }

    // Метод 2: Получить аватарку из БД по ID аватара
    public Avatar getAvatarFromDb(Long id) {
        return avatarRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Avatar not found in DB"));
    }

    // Метод 3: Получить аватарку с диска по ID аватара
    public byte[] getAvatarFromDisk(Long id) throws IOException {
        Avatar avatar = avatarRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Avatar not found"));

        Path filePath = Path.of(avatar.getFilePath());
        return Files.readAllBytes(filePath);
    }

    // Метод 4: Получить все аватарки с пагинацией
    public Page<Avatar> getAllAvatars(Pageable pageable) {
        return avatarRepository.findAll(pageable);
    }
}