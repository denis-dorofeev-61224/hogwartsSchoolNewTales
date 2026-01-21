package ru.hogwarts.school.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import java.util.Objects;

@Entity
@Table(
        name = "student",
        uniqueConstraints = {
                @UniqueConstraint(name = "unique_student_name", columnNames = {"name"})
        }
)
public class Student {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotNull
    private String name;

    @Min(16)
    private int age = 20; // Значение по умолчанию 20

    private String additionalSkills;

    // Восстанавливаем связь с Faculty
    @ManyToOne
    @JoinColumn(name = "faculty_id")
    private Faculty faculty;

    // Конструкторы
    public Student() {
    }

    public Student(Long id, String name, int age, String additionalSkills, Faculty faculty) {
        this.id = id;
        this.name = name;
        this.age = age;
        this.additionalSkills = additionalSkills;
        this.faculty = faculty;
    }

    // Геттеры
    public Long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }

    public String getAdditionalSkills() {
        return additionalSkills;
    }

    public Faculty getFaculty() {
        return faculty;
    }

    // Сеттеры
    public void setId(Long id) {
        this.id = id;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public void setAdditionalSkills(String additionalSkills) {
        this.additionalSkills = additionalSkills;
    }

    public void setFaculty(Faculty faculty) {
        this.faculty = faculty;
    }

    // equals, hashCode, toString
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Student student = (Student) o;
        return age == student.age &&
                Objects.equals(id, student.id) &&
                Objects.equals(name, student.name) &&
                Objects.equals(additionalSkills, student.additionalSkills) &&
                Objects.equals(faculty, student.faculty);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, name, age, additionalSkills, faculty);
    }

    @Override
    public String toString() {
        return "Student{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", age=" + age +
                ", additionalSkills='" + additionalSkills + '\'' +
                ", faculty=" + (faculty != null ? faculty.getName() : "null") +
                '}';
    }
}