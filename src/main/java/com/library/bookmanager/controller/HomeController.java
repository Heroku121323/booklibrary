package com.library.bookmanager.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

/**
 * Контроллер для обработки запросов к корневому URL приложения.
 * Перенаправляет пользователей на главную страницу со списком книг.
 */
@Controller
public class HomeController {

    /**
     * Обрабатывает запрос к корневому URL (/).
     * Перенаправляет на страницу со списком книг.
     * 
     * @return redirect на /books
     */
    @GetMapping("/")
    public String home() {
        return "redirect:/books";
    }
}

