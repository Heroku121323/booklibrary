package com.library.bookmanager.controller;

import com.library.bookmanager.model.Book;
import com.library.bookmanager.service.BookService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.List;

/**
 * Контроллер для обработки HTTP-запросов, связанных с управлением книгами.
 * Обрабатывает запросы и возвращает представления (Thymeleaf шаблоны).
 * 
 * @Controller - помечает класс как Spring MVC контроллер
 * @RequiredArgsConstructor - Lombok генерирует конструктор для final полей
 * @Slf4j - добавляет логгер для записи событий
 */
@Controller
@RequestMapping("/books")
@RequiredArgsConstructor
@Slf4j
public class BookController {

    /**
     * Сервис для работы с книгами.
     * Инжектируется автоматически через конструктор
     */
    private final BookService bookService;

    /**
     * Отображает главную страницу со списком всех книг.
     * Поддерживает опциональный параметр поиска.
     * 
     * GET /books или /books?search=название
     * 
     * @param search опциональный параметр поиска по названию
     * @param model модель для передачи данных в представление
     * @return имя шаблона для отображения
     */
    @GetMapping
    public String listBooks(@RequestParam(required = false) String search, Model model) {
        log.info("Запрос на отображение списка книг. Поиск: {}", search);
        
        List<Book> books;
        
        // Если указан параметр поиска, ищем книги по названию
        if (search != null && !search.trim().isEmpty()) {
            books = bookService.searchBooksByTitle(search);
            model.addAttribute("search", search);
        } else {
            // Иначе получаем все книги
            books = bookService.getAllBooks();
        }
        
        model.addAttribute("books", books);
        return "index";
    }

    /**
     * Отображает форму для добавления новой книги.
     * 
     * GET /books/new
     * 
     * @param model модель для передачи данных
     * @return имя шаблона формы
     */
    @GetMapping("/new")
    public String showAddForm(Model model) {
        log.info("Отображение формы добавления книги");
        model.addAttribute("book", new Book());
        model.addAttribute("isEdit", false);
        return "book-form";
    }

    /**
     * Обрабатывает отправку формы добавления новой книги.
     * 
     * POST /books
     * 
     * @param book объект книги из формы
     * @param bindingResult результаты валидации
     * @param redirectAttributes атрибуты для передачи сообщений после редиректа
     * @return redirect на главную страницу или возврат на форму при ошибках
     */
    @PostMapping
    public String addBook(@Valid @ModelAttribute("book") Book book,
                         BindingResult bindingResult,
                         RedirectAttributes redirectAttributes,
                         Model model) {
        log.info("Получен запрос на добавление книги: {}", book.getTitle());
        
        // Если есть ошибки валидации, возвращаем форму с ошибками
        if (bindingResult.hasErrors()) {
            log.warn("Ошибки валидации при добавлении книги: {}", bindingResult.getAllErrors());
            model.addAttribute("isEdit", false);
            return "book-form";
        }
        
        try {
            bookService.saveBook(book);
            redirectAttributes.addFlashAttribute("successMessage", 
                "Книга \"" + book.getTitle() + "\" успешно добавлена");
            return "redirect:/books";
        } catch (Exception e) {
            log.error("Ошибка при добавлении книги", e);
            model.addAttribute("errorMessage", "Ошибка при добавлении книги: " + e.getMessage());
            model.addAttribute("isEdit", false);
            return "book-form";
        }
    }

    /**
     * Отображает форму редактирования существующей книги.
     * 
     * GET /books/edit/{id}
     * 
     * @param id идентификатор книги
     * @param model модель для передачи данных
     * @param redirectAttributes атрибуты для сообщений
     * @return имя шаблона формы или редирект при ошибке
     */
    @GetMapping("/edit/{id}")
    public String showEditForm(@PathVariable Long id, 
                              Model model, 
                              RedirectAttributes redirectAttributes) {
        log.info("Отображение формы редактирования книги с ID: {}", id);
        
        return bookService.getBookById(id)
            .map(book -> {
                model.addAttribute("book", book);
                model.addAttribute("isEdit", true);
                return "book-form";
            })
            .orElseGet(() -> {
                redirectAttributes.addFlashAttribute("errorMessage", 
                    "Книга с ID " + id + " не найдена");
                return "redirect:/books";
            });
    }

    /**
     * Обрабатывает отправку формы редактирования книги.
     * 
     * POST /books/edit/{id}
     * 
     * @param id идентификатор книги
     * @param book обновлённые данные книги
     * @param bindingResult результаты валидации
     * @param redirectAttributes атрибуты для сообщений
     * @param model модель
     * @return redirect на главную или возврат на форму при ошибках
     */
    @PostMapping("/edit/{id}")
    public String updateBook(@PathVariable Long id,
                           @Valid @ModelAttribute("book") Book book,
                           BindingResult bindingResult,
                           RedirectAttributes redirectAttributes,
                           Model model) {
        log.info("Получен запрос на обновление книги с ID: {}", id);
        
        // Проверка ошибок валидации
        if (bindingResult.hasErrors()) {
            log.warn("Ошибки валидации при обновлении книги: {}", bindingResult.getAllErrors());
            model.addAttribute("isEdit", true);
            return "book-form";
        }
        
        try {
            bookService.updateBook(id, book);
            redirectAttributes.addFlashAttribute("successMessage", 
                "Книга \"" + book.getTitle() + "\" успешно обновлена");
            return "redirect:/books";
        } catch (RuntimeException e) {
            log.error("Ошибка при обновлении книги с ID: {}", id, e);
            redirectAttributes.addFlashAttribute("errorMessage", 
                "Ошибка при обновлении книги: " + e.getMessage());
            return "redirect:/books";
        }
    }

    /**
     * Удаляет книгу по ID.
     * 
     * GET /books/delete/{id}
     * 
     * @param id идентификатор книги
     * @param redirectAttributes атрибуты для сообщений
     * @return redirect на главную страницу
     */
    @GetMapping("/delete/{id}")
    public String deleteBook(@PathVariable Long id, RedirectAttributes redirectAttributes) {
        log.info("Получен запрос на удаление книги с ID: {}", id);
        
        try {
            bookService.deleteBook(id);
            redirectAttributes.addFlashAttribute("successMessage", 
                "Книга успешно удалена");
        } catch (RuntimeException e) {
            log.error("Ошибка при удалении книги с ID: {}", id, e);
            redirectAttributes.addFlashAttribute("errorMessage", 
                "Ошибка при удалении книги: " + e.getMessage());
        }
        
        return "redirect:/books";
    }
}

