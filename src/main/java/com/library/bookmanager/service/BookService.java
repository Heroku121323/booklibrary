package com.library.bookmanager.service;

import com.library.bookmanager.model.Book;

import java.util.List;
import java.util.Optional;

/**
 * Интерфейс сервиса для бизнес-логики работы с книгами.
 * Определяет контракт для операций управления книгами.
 */
public interface BookService {

    /**
     * Получить список всех книг.
     * 
     * @return список всех книг в библиотеке
     */
    List<Book> getAllBooks();

    /**
     * Получить книгу по ID.
     * 
     * @param id идентификатор книги
     * @return Optional с книгой, если найдена, или пустой Optional
     */
    Optional<Book> getBookById(Long id);

    /**
     * Сохранить новую книгу.
     * 
     * @param book объект книги для сохранения
     * @return сохранённая книга с присвоенным ID
     */
    Book saveBook(Book book);

    /**
     * Обновить существующую книгу.
     * 
     * @param id идентификатор книги для обновления
     * @param book объект книги с новыми данными
     * @return обновлённая книга
     * @throws RuntimeException если книга с указанным ID не найдена
     */
    Book updateBook(Long id, Book book);

    /**
     * Удалить книгу по ID.
     * 
     * @param id идентификатор книги для удаления
     */
    void deleteBook(Long id);

    /**
     * Поиск книг по названию.
     * Выполняет поиск с учётом части названия (регистронезависимый).
     * 
     * @param title название или часть названия для поиска
     * @return список найденных книг
     */
    List<Book> searchBooksByTitle(String title);
}

