package ru.hogwarts.school.model;

import jakarta.persistence.*;
import java.util.Objects;

@Entity
public class Student {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;
    private int age;
    private String additionalSkills;

    // Убрали связь с Faculty, так как в этом ДЗ она не нужна
    // @ManyToOne
    // @JoinColumn(name = "faculty_id")
    // private Faculty faculty;

    public Student() {
    }

    // Конструктор с основными полями
    public Student(Long id, String name, int age, String additionalSkills) {
        this.id = id;
        this.name = name;
        this.age = age;
        this.additionalSkills = additionalSkills;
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

    // Убрали геттер для Faculty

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

    // Убрали сеттер для Faculty

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Student student = (Student) o;
        return age == student.age &&
                Objects.equals(id, student.id) &&
                Objects.equals(name, student.name) &&
                Objects.equals(additionalSkills, student.additionalSkills);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, name, age, additionalSkills);
    }

    @Override
    public String toString() {
        return "Student{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", age=" + age +
                ", additionalSkills='" + additionalSkills + '\'' +
                '}';
    }
}