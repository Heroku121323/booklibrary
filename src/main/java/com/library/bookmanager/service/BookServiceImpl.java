package com.library.bookmanager.service;

import com.library.bookmanager.model.Book;
import com.library.bookmanager.repository.BookRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

/**
 * Реализация сервиса для работы с книгами.
 * Содержит бизнес-логику и координирует работу с репозиторием.
 * 
 * @Service - помечает класс как Spring-компонент бизнес-логики
 * @RequiredArgsConstructor - Lombok генерирует конструктор для final полей
 * @Slf4j - Lombok добавляет логгер для записи событий
 * @Transactional - обеспечивает транзакционность операций
 */
@Service
@RequiredArgsConstructor
@Slf4j
@Transactional
public class BookServiceImpl implements BookService {

    /**
     * Репозиторий для доступа к данным книг.
     * final поле автоматически инжектится через конструктор (RequiredArgsConstructor)
     */
    private final BookRepository bookRepository;

    /**
     * {@inheritDoc}
     */
    @Override
    @Transactional(readOnly = true)
    public List<Book> getAllBooks() {
        log.info("Получение списка всех книг");
        return bookRepository.findAll();
    }

    /**
     * {@inheritDoc}
     */
    @Override
    @Transactional(readOnly = true)
    public Optional<Book> getBookById(Long id) {
        log.info("Поиск книги с ID: {}", id);
        return bookRepository.findById(id);
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public Book saveBook(Book book) {
        log.info("Сохранение новой книги: {}", book.getTitle());
        // Дополнительная валидация бизнес-правил
        validateBook(book);
        return bookRepository.save(book);
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public Book updateBook(Long id, Book book) {
        log.info("Обновление книги с ID: {}", id);
        
        // Проверяем, существует ли книга
        Book existingBook = bookRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Книга с ID " + id + " не найдена"));
        
        // Валидация новых данных
        validateBook(book);
        
        // Обновляем поля существующей книги
        existingBook.setTitle(book.getTitle());
        existingBook.setAuthor(book.getAuthor());
        existingBook.setYear(book.getYear());
        
        return bookRepository.save(existingBook);
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public void deleteBook(Long id) {
        log.info("Удаление книги с ID: {}", id);
        
        // Проверяем существование книги перед удалением
        if (!bookRepository.existsById(id)) {
            throw new RuntimeException("Книга с ID " + id + " не найдена");
        }
        
        bookRepository.deleteById(id);
    }

    /**
     * {@inheritDoc}
     */
    @Override
    @Transactional(readOnly = true)
    public List<Book> searchBooksByTitle(String title) {
        log.info("Поиск книг по названию: {}", title);
        
        // Если поисковая строка пустая, возвращаем все книги
        if (title == null || title.trim().isEmpty()) {
            return getAllBooks();
        }
        
        return bookRepository.findByTitleContainingIgnoreCase(title);
    }

    /**
     * Метод для валидации книги на уровне бизнес-логики.
     * Проверяет дополнительные правила, которые не покрываются аннотациями валидации.
     * 
     * @param book книга для валидации
     * @throws IllegalArgumentException если данные некорректны
     */
    private void validateBook(Book book) {
        if (book.getTitle() == null || book.getTitle().trim().isEmpty()) {
            throw new IllegalArgumentException("Название книги не может быть пустым");
        }
        
        if (book.getAuthor() == null || book.getAuthor().trim().isEmpty()) {
            throw new IllegalArgumentException("Автор книги не может быть пустым");
        }
        
        if (book.getYear() == null || book.getYear() <= 0) {
            throw new IllegalArgumentException("Год издания должен быть положительным числом");
        }
        
        // Проверка на разумный год издания (не в будущем и не слишком старый)
        int currentYear = java.time.Year.now().getValue();
        if (book.getYear() > currentYear) {
            throw new IllegalArgumentException("Год издания не может быть в будущем");
        }
        
        if (book.getYear() < 1000) {
            throw new IllegalArgumentException("Год издания должен быть не менее 1000");
        }
    }
}

