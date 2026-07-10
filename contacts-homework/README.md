# Домашняя работа: управление контактами

Проект содержит две задачи:

- `task1-rest-api` — REST API на Spring Boot;
- `task2-spring-jdbc` — ContactDao на Spring JDBC для PostgreSQL.

## Требования

- JDK 17+
- Maven 3.9+
- PostgreSQL 14+ для ручной проверки второй задачи

## Запуск всех тестов

```bash
mvn clean test
```

## Задача 1

```bash
cd task1-rest-api
mvn spring-boot:run
```

Эндпоинты:

- `GET /contacts`
- `GET /contact/{contactId}`
- `POST /contacts`
- `PUT /contacts/{contactId}`

Пример:

```bash
curl -X POST http://localhost:8080/contacts   -H "Content-Type: application/json"   -d '{"firstName":"Иван","lastName":"Петров","phone":"+79990001122","email":"ivan@example.com"}'
```

## Задача 2

Создать БД:

```sql
CREATE DATABASE contacts_db;
```

Таблица описана в:

```text
task2-spring-jdbc/src/main/resources/schema.sql
```

Настройки подключения находятся в:

```text
task2-spring-jdbc/src/main/resources/jdbc.properties
```

Можно задать переменные окружения:

```bash
export JDBC_URL=jdbc:postgresql://localhost:5432/contacts_db
export JDBC_USERNAME=postgres
export JDBC_PASSWORD=your_password
```

Запуск тестов:

```bash
cd task2-spring-jdbc
mvn clean test
```

Тесты DAO используют H2 в режиме совместимости с PostgreSQL.

## Загрузка в GitHub

```bash
git init
git add .
git commit -m "Complete contacts homework"
git branch -M main
git remote add origin https://github.com/YOUR_USERNAME/contacts-homework.git
git push -u origin main
```
