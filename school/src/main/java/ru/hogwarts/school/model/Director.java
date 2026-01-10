package ru.hogwarts.school.model;

import jakarta.persistence.*;

@Entity
public class Director {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;
    private int age;

    // Геттеры и сеттеры
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public int getAge() { return age; }
    public void setAge(int age) { this.age = age; }

    // НОВЫЙ МЕТОД: Получить имя и возраст одной строкой
    public String getNameAndAge() {
        return name + " (" + age + " лет)";
    }
}