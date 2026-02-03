package ru.hogwarts.school.controller;

import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import ru.hogwarts.school.model.Avatar;
import ru.hogwarts.school.service.AvatarService;
import org.springframework.data.domain.Page;       //добавляем эти
import org.springframework.data.domain.PageRequest;//импорты для
import org.springframework.data.domain.Pageable;   //нашего задания)))

import java.io.IOException;

@RestController
@RequestMapping("/avatar")
public class AvatarController {
    private final AvatarService avatarService;

    public AvatarController(AvatarService avatarService) {
        this.avatarService = avatarService;
    }

    // 1. ЭНДПОЙНТ: Загрузка картинки (сохраняет и в БД, и на диск)
    @PostMapping(value = "/upload", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public ResponseEntity<Avatar> uploadAvatar(
            @RequestParam Long studentId,
            @RequestParam MultipartFile file) {

        try {
            Avatar avatar = avatarService.uploadAvatar(studentId, file);
            return ResponseEntity.ok(avatar);
        } catch (IOException e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }

    // 2. ЭНДПОЙНТ: Возвращает картинку из БД
    @GetMapping("/{id}/db")
    public ResponseEntity<byte[]> getAvatarFromDb(@PathVariable Long id) {
        Avatar avatar = avatarService.getAvatarFromDb(id);

        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.parseMediaType(avatar.getMediaType()));
        headers.setContentLength(avatar.getData().length);

        return ResponseEntity.ok()
                .headers(headers)
                .body(avatar.getData());
    }

    // 3. ЭНДПОЙНТ: Возвращает картинку из директории
    @GetMapping("/{id}/file")
    public ResponseEntity<byte[]> getAvatarFromFile(@PathVariable Long id) {
        try {
            byte[] data = avatarService.getAvatarFromDisk(id);
            Avatar avatar = avatarService.getAvatarFromDb(id); // для получения mediaType

            HttpHeaders headers = new HttpHeaders();
            headers.setContentType(MediaType.parseMediaType(avatar.getMediaType()));
            headers.setContentLength(data.length);

            return ResponseEntity.ok()
                    .headers(headers)
                    .body(data);
        } catch (IOException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
    }

    // 4. ЭНДПОЙНТ: Получить все аватарки с пагинацией
    @GetMapping
    public ResponseEntity<Page<Avatar>> getAllAvatars(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {

        Pageable pageable = PageRequest.of(page, size);
        Page<Avatar> avatarsPage = avatarService.getAllAvatars(pageable);
        return ResponseEntity.ok(avatarsPage);
    }
}