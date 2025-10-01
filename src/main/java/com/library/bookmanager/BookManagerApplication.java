package com.library.bookmanager;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * Главный класс приложения Book Manager.
 * Точка входа в Spring Boot приложение.
 * 
 * @SpringBootApplication объединяет следующие аннотации:
 * - @Configuration: помечает класс как источник определений бинов
 * - @EnableAutoConfiguration: включает автоматическую конфигурацию Spring Boot
 * - @ComponentScan: включает сканирование компонентов в текущем пакете и подпакетах
 */
@SpringBootApplication
public class BookManagerApplication {

    /**
     * Точка входа в приложение.
     * Запускает Spring Boot приложение.
     * 
     * @param args аргументы командной строки
     */
    public static void main(String[] args) {
        SpringApplication.run(BookManagerApplication.class, args);
    }
}

