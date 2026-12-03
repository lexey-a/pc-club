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
- ./mvnw spring-boot:run        #Linux
- mvnw.cmd spring-boot:run      #Windows cmd

Приложение: http://localhost:8080


## API

### ComputerController
| Метод  | Путь                  | Описание                     | Коды ответа        |
|--------|-----------------------|------------------------------|--------------------|
| GET    | `/api/computers`      | список компьютеров           | 200                |
| GET    | `/api/computers/{id}` | компьютер по id              | 200, 404           |
| POST   | `/api/computers`      | создать компьютер            | 201, 400, 409      |
| PUT    | `/api/computers/{id}` | заменить все изменяемые поля | 200, 400, 404, 409 |
| PATCH  | `/api/computers/{id}` | изменить переданные поля     | 200, 400, 404, 409 |
| DELETE | `/api/computers/{id}` | удалить компьютер            | 204, 404, 409      |

POST и PUT требует поля (`number`, `zone`, `hourlyPrice`). 
PATCH принимает любую комбинацию из описанных полей, при этом не переданные поля остаются неизменными.


### SessionController
| Метод | Путь            | Описание       | Коды ответа        |
|-------|-----------------|----------------|--------------------|
| POST  | `/api/sessions` | создать сессию | 201, 400, 404, 409 |

POST требует поле `id` (id сущности Computer, PK from table computers)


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

PrimaryKey `id` генерируется `GenerationType.IDENTITY`

### Таблица `sessions`

| Колонка          | Тип             | Ограничения                                                            |
|------------------|-----------------|------------------------------------------------------------------------|
| `id`             | `bigint`        | identity, primary key                                                  |
| `computer_id`    | `bigint`        | not null, FK → `computers(id)`, uidx WHERE `session_status = 'ACTIVE'` |
| `started_at`     | `timestamp`     | not null                                                               |
| `finished_at`    | `timestamp`     | nullable, check: `finished_at >= started_at OR finished_at IS NULL`    |
| `session_status` | `varchar(20)`   | not null, check: `ACTIVE`, `FINISHED`                                  |
| `price_per_hour` | `decimal(10,2)` | not null, check `> 0`                                                  |
| `total_cost`     | `decimal(10,2)` | nullable, check: `>= 0 OR IS NULL`                                     |

### Соответствие типов

| Поле сущности Java | Тип Java               | Колонка таблицы  | Тип PostgreSQL  |
|--------------------|------------------------|------------------|-----------------|
| `id`               | `Long`                 | `id`             | `bigint`        |
| `computer`         | `Computer`             | `computer_id`    | `bigint`        |
| `startedAt`        | `LocalDateTime`        | `started_at`     | `timestamp`     |
| `finishedAt`       | `LocalDateTime`        | `finished_at`    | `timestamp`     |
| `sessionStatus`    | `SessionStatus` (enum) | `session_status` | `varchar(20)`   |
| `pricePerHour`     | `BigDecimal`           | `price_per_hour` | `decimal(10,2)` |
| `totalCost`        | `BigDecimal`           | `total_cost`     | `decimal(10,2)` |

PrimaryKey `id` генерируется `GenerationType.IDENTITY`

### Миграции Flyway

Каталог: `src/main/resources/db/migration`

| Файл                         | Содержание                       |
|------------------------------|----------------------------------|
| `V1__create_computers.sql`   | таблица `computers`, ограничения |
| `V2__add_demo_computers.sql` | демо-данные                      |
| `V3__create_sessions.sql`    | таблица `sessions`, ограничения  |


## Структура проекта

```
src/main/java/ru/avakov/pcclub/
├── controller/                                         маршруты, приём и передача JSON
│   ├── ComputerController.java                         
│   └── SessionController.java                          
├── dto/                                                
│   ├── ComputerResponse.java                           исходящий DTO                  (Computer)
│   ├── CreateComputerRequest.java                      POST                           (Computer)
│   ├── CreateSessionRequest.java                       POST                           (Session)
│   ├── PatchComputerRequest.java                       PATCH                          (Computer)
│   ├── PutComputerRequest.java                         PUT                            (Computer)
│   └── SessionResponse.java                            исходящий DTO                  (Session)
├── entity/                                             
│   ├── Computer.java                                   Сущность
│   ├── ComputerStatus.java                             enum
│   ├── Session.java                                    Сущность
│   ├── SessionStatus.java                              enum
│   └── Zone.java                                       enum
│ 
├── exception/                                          см. раздел Custom Exceptions
│   │
│   ├── ComputerIsOccupiedNowException.java             
│   ├── ComputerNotFoundException.java                  
│   ├── ComputerNumberAlreadyExistException.java        
│   └── ComputerOnMaintenanceException.java             
├── mapper/                                             преобразование сущностей в DTO
│   ├── ComputerMapper.java                             
│   └── SessionMapper.java                              
├── repository/                                         Spring Data JPA Repository
│   ├── ComputerRepository.java                         
│   └── SessionRepository.java                          
├── service/                                            Бизнес-логика, проверки исключений
│   ├── ComputerService.java                            
│   └── SessionService.java                             
└── PcClubApplication.java                              Spring Application

src/main/resources/
├── db/                                                 
│   └── migration/                                      Миграции Flyway
│       │
│       ├── V1__create_computers.sql                    Создание таблицы computers
│       ├── V2__add_demo_computers.sql                  Добавление демо-записей в Computers
│       └── V3__create_sessions.sql                     Создание таблицы sessions
│
└── application.yaml                                    Spring Application Configuration

src/test/java/ru/avakov/pcclub/
├── ComputerServiceTest.java                            Тест слоя ComputerService
└── PcClubApplicationTests.java                         Spring Boot Application Test
```


## Custom Exceptions

| Ситуация                                                         | Исключение                            | HTTP-код |
|------------------------------------------------------------------|---------------------------------------|----------|
| компьютер с указанным id не найден                               | `ComputerNotFoundException`           | 404      |
| указанный номер уже существует в базе                            | `ComputerNumberAlreadyExistException` | 409      |
| удаление компьютера со статусом `OCCUPIED`                       | `ComputerIsOccupiedNowException`      | 409      |
| попытка создания сессии на компьютере со статусом `OCCUPIED`     | `ComputerIsOccupiedNowException`      | 409      |
| попытка создания сессии  на компьютере со статусом `MAINTENANCE` | `ComputerOnMaintenanceException`      | 409      |


## Тесты

| Тест                     | Что проверяет                                                         | Требуется подключенная БД |
|--------------------------|-----------------------------------------------------------------------|---------------------------|
| `PcClubApplicationTests` | запуск контекста Spring, подключение к БД, применение миграций        | да                        |
| `ComputerServiceTest`    | тестирование сервисного слоя, репозиторий и маппер подменены Mock'ами | нет                       |


## В разработке

- Закрытие, расчет стоимости сессий
- Клиенты и тарифы
- Глобальный обработчик ошибок
- Аутентификация и роли
- OpenAPI, Docker-образ