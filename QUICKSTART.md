# 🚀 Быстрый старт

## Запуск приложения

### Требования
- Java 17 или выше
- Maven 3.6+ (или используйте встроенный Maven Wrapper)

### Шаг 1: Сборка проекта
```bash
cd bookmanager
mvn clean install
```

### Шаг 2: Запуск приложения
```bash
mvn spring-boot:run
```

Или можно запустить JAR файл:
```bash
java -jar target/bookmanager-1.0.0.jar
```

### Шаг 3: Открытие в браузере
Откройте браузер и перейдите по адресу:
```
http://localhost:8080
```
или
```
http://localhost:8080/books
```

## Доступ к консоли H2 Database
```
http://localhost:8080/h2-console
```

**Параметры подключения:**
- JDBC URL: `jdbc:h2:mem:bookdb`
- User Name: `sa`
- Password: _(оставьте пустым)_

## Тестовые данные
При запуске приложения автоматически загружаются 8 тестовых книг для демонстрации функциональности.

## Основные URL
- Главная страница: `http://localhost:8080/books`
- Добавить книгу: `http://localhost:8080/books/new`
- H2 консоль: `http://localhost:8080/h2-console`

## Возможные проблемы

### Порт 8080 занят
Измените порт в `application.properties`:
```properties
server.port=8081
```

### Maven не найден
Установите Maven или используйте Maven Wrapper:
```bash
./mvnw spring-boot:run  # Linux/Mac
mvnw.cmd spring-boot:run  # Windows
```

### Ошибка компиляции
Убедитесь, что установлена Java 17+:
```bash
java -version
```

Должно быть: `java version "17"` или выше.

---

**Приятного использования! 📚✨**

