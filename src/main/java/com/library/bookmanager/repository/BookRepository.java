package com.library.bookmanager.repository;

import com.library.bookmanager.model.Book;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * Репозиторий для работы с сущностью Book.
 * Интерфейс наследует JpaRepository, который предоставляет готовые методы для CRUD операций.
 * 
 * @Repository - помечает интерфейс как компонент доступа к данным
 * Spring Data JPA автоматически создаёт реализацию этого интерфейса
 * 
 * JpaRepository<Book, Long> - параметры:
 * - Book: тип сущности
 * - Long: тип первичного ключа
 */
@Repository
public interface BookRepository extends JpaRepository<Book, Long> {

    /**
     * Поиск книг по названию (с учетом части названия).
     * Spring Data JPA автоматически генерирует SQL-запрос на основе имени метода.
     * 
     * Метод выполняет SQL: SELECT * FROM books WHERE title LIKE %title%
     * 
     * @param title название или часть названия книги для поиска
     * @return список книг, содержащих указанную строку в названии
     */
    List<Book> findByTitleContainingIgnoreCase(String title);

    /**
     * Поиск книг по автору.
     * 
     * @param author имя автора
     * @return список книг указанного автора
     */
    List<Book> findByAuthor(String author);

    /**
     * Поиск книг по году издания.
     * 
     * @param year год издания
     * @return список книг, изданных в указанном году
     */
    List<Book> findByYear(Integer year);
}

