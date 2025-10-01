package com.library.bookmanager.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * Сущность Book представляет книгу в системе управления библиотекой.
 * Класс используется Spring Data JPA для маппинга таблицы базы данных.
 * 
 * @Entity - указывает, что класс является JPA-сущностью
 * @Table - определяет имя таблицы в базе данных
 * @Data - Lombok генерирует геттеры, сеттеры, toString, equals и hashCode
 * @NoArgsConstructor - Lombok генерирует конструктор без параметров
 * @AllArgsConstructor - Lombok генерирует конструктор со всеми параметрами
 */
@Entity
@Table(name = "books")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Book {

    /**
     * Уникальный идентификатор книги.
     * @Id - помечает поле как первичный ключ
     * @GeneratedValue - автоматическая генерация значения ID
     * IDENTITY - стратегия генерации, использует автоинкремент базы данных
     */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    /**
     * Название книги.
     * @NotBlank - валидация: поле не должно быть пустым или содержать только пробелы
     * @Column - определяет параметры столбца в базе данных
     */
    @NotBlank(message = "Название книги обязательно")
    @Column(nullable = false)
    private String title;

    /**
     * Автор книги.
     * @NotBlank - валидация: поле не должно быть пустым
     */
    @NotBlank(message = "Автор книги обязателен")
    @Column(nullable = false)
    private String author;

    /**
     * Год издания книги.
     * @NotNull - поле не может быть null
     * @Min - минимальное значение года должно быть больше 0
     */
    @NotNull(message = "Год издания обязателен")
    @Min(value = 1, message = "Год издания должен быть больше 0")
    @Column(name = "publication_year", nullable = false)
    private Integer year;

    /**
     * Конструктор для создания книги без ID (ID генерируется автоматически).
     * 
     * @param title название книги
     * @param author автор книги
     * @param year год издания
     */
    public Book(String title, String author, Integer year) {
        this.title = title;
        this.author = author;
        this.year = year;
    }
}

