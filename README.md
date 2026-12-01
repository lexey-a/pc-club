# Проект в разработке

Учебный REST API проект для учёта компьютеров в компьютерном клубе.


## Стек проекта

| Компонент                             | Версия        |
|---------------------------------------|---------------|
| Java                                  | 21            |
| Spring Boot                           | 4.1.2         |
| Spring Web MVC                        | входит в Boot |
| Spring Data JPA / Hibernate           | входит в Boot |
| Bean Validation (Hibernate Validator) | входит в Boot |
| PostgreSQL                            | 17            |
| Flyway                                | входит в Boot |
| Maven wrapper                         | -             |
| Docker Compose                        | -             |
| JUnit 5 / Mockito                     | -             |


## Запуск

# 1. Запуск PostgreSQL
docker compose up -d

# 2. Запуск приложения
./mvnw spring-boot:run        Linux
mvnw.cmd spring-boot:run      Windows

Приложение: http://localhost:8080


## API

| Метод  | Путь                  | Описание                     | Коды ответа        |
|--------|-----------------------|------------------------------|--------------------|
| GET    | `/api/computers`      | список компьютеров           | 200                |
| GET    | `/api/computers/{id}` | компьютер по id              | 200, 404           |
| POST   | `/api/computers`      | создать компьютер            | 201, 400, 409      |
| PUT    | `/api/computers/{id}` | заменить все изменяемые поля | 200, 400, 404, 409 |
| PATCH  | `/api/computers/{id}` | изменить переданные поля     | 200, 400, 404, 409 |
| DELETE | `/api/computers/{id}` | удалить компьютер            | 204, 404, 409, 500 |

Поля `id`, `status`, `createdAt` назначаются сервером и во входных DTO отсутствуют.

PUT требует поля (`number`, `zone`, `hourlyPrice`). 
PATCH принимает любую комбинацию из описанных полей, при этом не переданные поля остаются неизменными.


## База данных

### Таблица `computers`

| Колонка        | Тип             | Ограничения                                             |
|----------------|-----------------|---------------------------------------------------------|
| `id`           | `bigint`        | identity, primary key                                   |
| `number`       | `varchar(20)`   | not null, unique                                        |
| `zone`         | `varchar(20)`   | not null, check: `BASE`, `VIP`, `PRIVATE`               |
| `status`       | `varchar(20)`   | not null, check: `AVAILABLE`, `OCCUPIED`, `MAINTENANCE` |
| `hourly_price` | `numeric(10,2)` | not null, check `> 0`                                   |
| `created_at`   | `timestamptz`   | not null, default `now()`                               |

### Соответствие типов

| Поле сущности Java | Тип Java                | Колонка таблицы | Тип PostgreSQL  |
|--------------------|-------------------------|-----------------|-----------------|
| `id`               | `Long`                  | `id`            | `bigint`        |
| `number`           | `String`                | `number`        | `varchar(20)`   |
| `zone`             | `Zone` (enum)           | `zone`          | `varchar(20)`   |
| `status`           | `ComputerStatus` (enum) | `status`        | `varchar(20)`   |
| `hourlyPrice`      | `BigDecimal`            | `hourly_price`  | `numeric(10,2)` |
| `createdAt`        | `Instant`               | `created_at`    | `timestamptz`   |

Первичный ключ `id` генерируется `GenerationType.IDENTITY`

### Миграции Flyway

Каталог: `src/main/resources/db/migration`

| Файл                          | Содержание                       |
|-------------------------------|----------------------------------|
| `V1__create_computers.sql`    | таблица `computers`, ограничения |
| `V2__seed_demo_computers.sql` | демо-данные                      |


## Структура проекта

```
src/main/java/ru/avakovip/pcclub/
├── PcClubApplication.java        точка входа Spring приложения
├── controller/
│   └── ComputerController        маршруты, приём и передача JSON
├── service/
│   └── ComputerService           проверки, бизнес-правила
├── repository/
│   └── ComputerRepository        Spring Data JPA
├── entity/
│   ├── Computer                  сущность
│   ├── Zone                      enum
│   └── ComputerStatus            enum
├── dto/
│   ├── ComputerResponse          выходные данные
│   ├── CreateComputerRequest     входные данные POST
│   ├── PatchComputerRequest      входные данные PATCH 
│   └── PutComputerRequest        входные данные PUT
├── mapper/
│   └── ComputerMapper            превращает сущность в DTO
└── exception/                    см. раздел custom exceptions
    ├── ComputerIsOccupiedNowException
    ├── ComputerNotFoundException
    └── ComputerNumberAlreadyExistException

src/main/resources/
├── application.yaml              конфигурация Spring приложения
└── db/migration/                 миграции Flyway

src/test/java/ru/avakovip/pcclub/
├── PcClubApplicationTests        Spring Boot test
└── service/ComputerServiceTest   Тест сервисного слоя
```


## Custom exceptions

| Ситуация                                   | Исключение                            | HTTP-код |
|--------------------------------------------|---------------------------------------|----------|
| компьютер с указанным id не найден         | `ComputerNotFoundException`           | 404      |
| указанный номер уже существует в базе      | `ComputerNumberAlreadyExistException` | 409      |
| удаление компьютера со статусом `OCCUPIED` | `ComputerIsOccupiedNowException`      | 409      |


## Тесты

| Тест                     | Что проверяет                                                         | Требуется подключенная БД |
|--------------------------|-----------------------------------------------------------------------|---------------------------|
| `PcClubApplicationTests` | запуск контекста Spring, подключение к БД, применение миграций        | да                        |
| `ComputerServiceTest`    | тестирование сервисного слоя, репозиторий и маппер подменены Mock'ами | нет                       |


## В разработке

- Открытие, закрытие, расчет стоимости сессий
- Клиенты и тарифы
- Глобальный обработчик ошибок
- Аутентификация и роли
- OpenAPI, Docker-образ приложения