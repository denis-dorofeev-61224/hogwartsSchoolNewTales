package ru.hogwarts.school.controller;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.stream.LongStream;

@RestController
public class InfoController {

    @Value("${server.port}")
    private String port;

    @GetMapping("/port")
    public String getPort() {
        return "Текущий порт: " + port;
    }

    /**
     * Эндпоинт для шага 4: вычисление суммы чисел от 1 до 1_000_000 с оптимизацией.
     * Используем параллельный стрим и LongStream.rangeClosed для максимальной производительности.
     * Возвращаем long, так как результат 500000500000 не помещается в int.
     */
    @GetMapping("/sum-optimized")
    public long calculateSumOptimized() {
        return LongStream.rangeClosed(1, 1_000_000)
                .parallel()
                .sum();
    }

    // Для демонстрации исходного медленного варианта (необязательно, можно закомментировать)
    /*
    @GetMapping("/sum-original")
    public int sumOriginal() {
        return Stream.iterate(1, a -> a + 1)
                .limit(1_000_000)
                .reduce(0, Integer::sum); // переполнение int
    }
    */
}