# 📚 Book Manager - Система управления библиотекой

![Java](https://img.shields.io/badge/Java-17-orange?style=flat-square&logo=java)
![Spring Boot](https://img.shields.io/badge/Spring%20Boot-3.2.0-brightgreen?style=flat-square&logo=spring)
![Maven](https://img.shields.io/badge/Maven-3.9+-red?style=flat-square&logo=apache-maven)
![License](https://img.shields.io/badge/License-MIT-blue?style=flat-square)

Современное веб-приложение для управления библиотекой книг, разработанное на **Spring Boot** с использованием **Thymeleaf** и базы данных **H2/PostgreSQL**.

## 🎯 О проекте

Book Manager - это полнофункциональное CRUD-приложение, которое демонстрирует:
- ✅ Чистую архитектуру с разделением на слои (MVC паттерн)
- ✅ Работу с Spring Boot, Spring Data JPA и Thymeleaf
- ✅ Валидацию данных на всех уровнях
- ✅ Современный и адаптивный UI
- ✅ RESTful подход к организации контроллеров

## 🌟 Возможности

- 📖 **Просмотр библиотеки** - список всех книг с детальной информацией
- ➕ **Добавление книг** - форма с валидацией полей
- ✏️ **Редактирование** - изменение информации о существующих книгах
- 🗑️ **Удаление** - удаление книг с подтверждением
- 🔍 **Поиск** - поиск книг по названию (регистронезависимый)
- 🎨 **Современный UI** - красивый интерфейс с градиентами и анимациями
- 📊 **H2 Console** - встроенная консоль для работы с базой данных

## 🛠 Технологический стек

### Backend
- **Java 17** - основной язык программирования
- **Spring Boot 3.2.0** - фреймворк для создания приложения
  - Spring MVC - веб-слой
  - Spring Data JPA - работа с базой данных
  - Spring Validation - валидация данных
- **Hibernate** - ORM для работы с БД
- **Lombok** - сокращение boilerplate кода

### Frontend
- **Thymeleaf** - серверный шаблонизатор
- **HTML5/CSS3** - разметка и стилизация
- **Vanilla JavaScript** - интерактивность

### База данных
- **H2** - встроенная база данных (по умолчанию)
- **PostgreSQL** - опциональная поддержка

### Сборка
- **Maven 3.9+** - система сборки и управления зависимостями

## 📁 Структура проекта

```
bookmanager/
├── src/
│   └── main/
│       ├── java/com/library/bookmanager/
│       │   ├── BookManagerApplication.java    # Главный класс
│       │   ├── controller/                     # MVC контроллеры
│       │   │   ├── BookController.java
│       │   │   └── HomeController.java
│       │   ├── service/                        # Бизнес-логика
│       │   │   ├── BookService.java
│       │   │   └── BookServiceImpl.java
│       │   ├── repository/                     # Доступ к данным
│       │   │   └── BookRepository.java
│       │   └── model/                          # JPA сущности
│       │       └── Book.java
│       └── resources/
│           ├── application.properties          # Конфигурация
│           ├── data.sql                        # Тестовые данные
│           └── templates/                      # Thymeleaf шаблоны
│               ├── index.html
│               └── book-form.html
├── pom.xml                                     # Maven конфигурация
└── README.md                                   # Документация
```

## 🚀 Быстрый старт

### Предварительные требования

- ☕ **Java 17** или выше - [Скачать](https://www.oracle.com/java/technologies/downloads/)
- 📦 **Maven 3.6+** - [Скачать](https://maven.apache.org/download.cgi)

### Установка и запуск

1. **Клонируйте репозиторий**
   ```bash
   git clone https://github.com/Heroku121323/booklibrary.git
   cd booklibrary
   ```

2. **Соберите проект**
   ```bash
   mvn clean install
   ```

3. **Запустите приложение**
   ```bash
   mvn spring-boot:run
   ```

4. **Откройте в браузере**
   ```
   http://localhost:8080
   ```

### Альтернативный способ - через JAR

```bash
mvn clean package
java -jar target/bookmanager-1.0.0.jar
```

## 🎮 Использование

### Главная страница
Открыть список всех книг:
```
http://localhost:8080/books
```

### H2 Database Console
Доступ к консоли базы данных:
```
http://localhost:8080/h2-console
```

**Параметры подключения:**
- JDBC URL: `jdbc:h2:mem:bookdb`
- Username: `sa`
- Password: _(оставьте пустым)_

## 📸 Скриншоты

### Главная страница
Список всех книг с возможностью поиска, добавления, редактирования и удаления.

### Форма добавления/редактирования
Валидация полей в реальном времени с информативными сообщениями об ошибках.

## 🔧 Конфигурация

### Использование PostgreSQL

Для использования PostgreSQL вместо H2:

1. **Установите PostgreSQL** и создайте базу данных:
   ```sql
   CREATE DATABASE bookdb;
   ```

2. **Отредактируйте** `src/main/resources/application.properties`:
   ```properties
   # Закомментируйте настройки H2 и раскомментируйте PostgreSQL:
   spring.datasource.url=jdbc:postgresql://localhost:5432/bookdb
   spring.datasource.username=postgres
   spring.datasource.password=your_password
   spring.datasource.driver-class-name=org.postgresql.Driver
   spring.jpa.database-platform=org.hibernate.dialect.PostgreSQLDialect
   spring.jpa.hibernate.ddl-auto=update
   ```

3. **Перезапустите** приложение

### Изменение порта

В `application.properties`:
```properties
server.port=8081
```

## 📊 API Endpoints

| Метод | URL | Описание |
|-------|-----|----------|
| `GET` | `/` | Редирект на главную страницу |
| `GET` | `/books` | Список всех книг |
| `GET` | `/books?search={title}` | Поиск книг по названию |
| `GET` | `/books/new` | Форма добавления книги |
| `POST` | `/books` | Сохранение новой книги |
| `GET` | `/books/edit/{id}` | Форма редактирования книги |
| `POST` | `/books/edit/{id}` | Обновление книги |
| `GET` | `/books/delete/{id}` | Удаление книги |

## 🏗 Архитектура

Проект следует **многослойной архитектуре** с четким разделением ответственности:

### Слои приложения

1. **Controller Layer** (Контроллеры)
   - Обработка HTTP-запросов
   - Валидация входных данных
   - Навигация между страницами

2. **Service Layer** (Сервисы)
   - Бизнес-логика приложения
   - Координация операций
   - Дополнительная валидация

3. **Repository Layer** (Репозитории)
   - Доступ к базе данных
   - Spring Data JPA интерфейсы
   - CRUD операции

4. **Model Layer** (Модели)
   - JPA сущности
   - Аннотации валидации
   - Маппинг базы данных

### Принципы разработки

- ✅ **Separation of Concerns** - разделение ответственности
- ✅ **Dependency Injection** - внедрение зависимостей через Spring
- ✅ **Don't Repeat Yourself (DRY)** - избегание дублирования кода
- ✅ **Single Responsibility Principle** - одна ответственность на класс

## 🧪 Тестирование

При запуске приложения автоматически загружаются **8 тестовых книг**:
- Война и мир (Лев Толстой, 1869)
- Преступление и наказание (Фёдор Достоевский, 1866)
- Мастер и Маргарита (Михаил Булгаков, 1967)
- 1984 (George Orwell, 1949)
- Гарри Поттер и философский камень (J.K. Rowling, 1997)
- Три товарища (Эрих Мария Ремарк, 1936)
- Маленький принц (Антуан де Сент-Экзюпери, 1943)
- Граф Монте-Кристо (Александр Дюма, 1844)

## ❗ Решение проблем

### Порт 8080 уже используется
```bash
# Измените порт в application.properties
server.port=8081
```

### Maven не установлен
```bash
# Ubuntu/Debian
sudo apt install maven

# Arch/Manjaro
sudo pacman -S maven

# macOS
brew install maven
```

### Ошибка подключения к базе данных
Убедитесь, что настройки в `application.properties` корректны.

## 🤝 Вклад в проект

Contributions, issues и feature requests приветствуются!

1. Fork проекта
2. Создайте ветку для фичи (`git checkout -b feature/AmazingFeature`)
3. Commit изменения (`git commit -m 'Add some AmazingFeature'`)
4. Push в ветку (`git push origin feature/AmazingFeature`)
5. Откройте Pull Request

## 📝 Лицензия

Этот проект создан в образовательных целях и распространяется свободно.

## 👨‍💻 Автор

Проект создан как демонстрация работы со Spring Boot, Spring Data JPA и Thymeleaf.

## 📚 Полезные ресурсы

- [Spring Boot Documentation](https://spring.io/projects/spring-boot)
- [Spring Data JPA](https://spring.io/projects/spring-data-jpa)
- [Thymeleaf Documentation](https://www.thymeleaf.org/documentation.html)
- [H2 Database](https://www.h2database.com/)
- [Maven Documentation](https://maven.apache.org/guides/)

## ⭐ Поддержка

Если проект был полезен, поставьте ⭐ на GitHub!

---

**Разработано с ❤️ используя Spring Boot**
