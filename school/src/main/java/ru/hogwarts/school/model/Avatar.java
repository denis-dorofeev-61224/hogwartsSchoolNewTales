package ru.hogwarts.school.model;

import jakarta.persistence.*;

@Entity
public class Avatar {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String filePath;      // путь к файлу на диске
    private long fileSize;        // размер файла в байтах
    private String mediaType;     // тип файла (image/jpeg, image/png)

    @Lob
    @Column(length = 1000000)    // для хранения файла в БД (1MB)
    private byte[] data;          // содержимое файла

    @OneToOne
    @JoinColumn(name = "student_id")
    private Student student;      // связь OneToOne со студентом

    // Пустой конструктор
    public Avatar() {}

    // Конструктор для тестов
    public Avatar(Long id, String filePath, long fileSize, String mediaType, Student student) {
        this.id = id;
        this.filePath = filePath;
        this.fileSize = fileSize;
        this.mediaType = mediaType;
        this.student = student;
    }

    // Геттеры
    public Long getId() { return id; }
    public String getFilePath() { return filePath; }
    public long getFileSize() { return fileSize; }
    public String getMediaType() { return mediaType; }
    public byte[] getData() { return data; }
    public Student getStudent() { return student; }

    // Сеттеры
    public void setId(Long id) { this.id = id; }
    public void setFilePath(String filePath) { this.filePath = filePath; }
    public void setFileSize(long fileSize) { this.fileSize = fileSize; }
    public void setMediaType(String mediaType) { this.mediaType = mediaType; }
    public void setData(byte[] data) { this.data = data; }
    public void setStudent(Student student) { this.student = student; }
}