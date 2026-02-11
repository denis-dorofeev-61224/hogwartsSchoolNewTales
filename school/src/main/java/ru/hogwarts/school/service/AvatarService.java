package ru.hogwarts.school.service;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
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
    private static final Logger log = LoggerFactory.getLogger(AvatarService.class);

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
        log.info("Was invoked method uploadAvatar for studentId = {}", studentId);
        log.debug("File name: {}, size: {}, content type: {}",
                file.getOriginalFilename(), file.getSize(), file.getContentType());

        // Находим студента
        Student student;
        try {
            student = studentRepository.findById(studentId)
                    .orElseThrow(() -> new RuntimeException("Student not found"));
        } catch (RuntimeException e) {
            log.error("Student not found with id = {}", studentId);
            throw e;
        }

        try {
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
            Avatar savedAvatar = avatarRepository.save(avatar);
            log.debug("Avatar saved successfully with id = {}", savedAvatar.getId());
            return savedAvatar;
        } catch (IOException e) {
            log.error("IO error while uploading avatar for studentId = {}", studentId, e);
            throw e;
        }
    }

    // Метод 2: Получить аватарку из БД по ID аватара
    public Avatar getAvatarFromDb(Long id) {
        log.info("Was invoked method getAvatarFromDb with id = {}", id);
        try {
            return avatarRepository.findById(id)
                    .orElseThrow(() -> new RuntimeException("Avatar not found in DB"));
        } catch (RuntimeException e) {
            log.error("Avatar not found in DB with id = {}", id);
            throw e;
        }
    }

    // Метод 3: Получить аватарку с диска по ID аватара
    public byte[] getAvatarFromDisk(Long id) throws IOException {
        log.info("Was invoked method getAvatarFromDisk with id = {}", id);
        Avatar avatar;
        try {
            avatar = avatarRepository.findById(id)
                    .orElseThrow(() -> new RuntimeException("Avatar not found"));
        } catch (RuntimeException e) {
            log.error("Avatar not found with id = {}", id);
            throw e;
        }

        try {
            Path filePath = Path.of(avatar.getFilePath());
            byte[] data = Files.readAllBytes(filePath);
            log.debug("Avatar file read from disk, size: {} bytes", data.length);
            return data;
        } catch (IOException e) {
            log.error("Failed to read avatar file for id = {}, path: {}", id, avatar.getFilePath(), e);
            throw e;
        }
    }

    // Метод 4: Получить все аватарки с пагинацией
    public Page<Avatar> getAllAvatars(Pageable pageable) {
        log.info("Was invoked method getAllAvatars with page = {}, size = {}",
                pageable.getPageNumber(), pageable.getPageSize());
        Page<Avatar> page = avatarRepository.findAll(pageable);
        log.debug("Total avatars fetched: {}, total pages: {}", page.getTotalElements(), page.getTotalPages());
        return page;
    }
}