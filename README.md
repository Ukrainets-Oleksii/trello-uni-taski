# Trello-My

Веб-додаток для управління задачами (аналог Trello) з повною підтримкою CRUD операцій та переміщення задач між списками.

## 📋 Опис проекту

Trello-My - це REST API додаток для управління задачами, розроблений на Spring Boot. Додаток дозволяє створювати дошки (boards), списки задач (task lists) та задачі (tasks), а також переміщувати задачі між списками та впорядковувати їх за позицією.

## 🏗️ Архітектура

Проект використовує архітектуру з розділенням на шари:
- **Controller** - обробка HTTP запитів
- **Service** - бізнес-логіка
- **Repository** - доступ до даних
- **Model** - сутності бази даних
- **DTO** - об'єкти для передачі даних

## 🚀 Технології

- **Java 17**
- **Spring Boot 3.5.7**
- **Spring Data JPA**
- **H2 Database** (in-memory)
- **Lombok**
- **Swagger/OpenAPI** для документації API
- **Maven** для збірки проекту

## 📦 Встановлення та запуск

### Вимоги
- Java 17 або вище
- Maven 3.6+

### Кроки встановлення

1. Клонуйте репозиторій:
```bash
git clone https://github.com/your-username/trello-my.git
cd trello-my
```

2. Зберіть проект:
```bash
mvn clean install
```

3. Запустіть додаток:
```bash
mvn spring-boot:run
```

4. Додаток буде доступний за адресою: `http://localhost:8080`

5. Swagger UI доступний за адресою: `http://localhost:8080/swagger-ui.html`

6. H2 Console доступний за адресою: `http://localhost:8080/h2-console`

## 📚 API Документація

### Дошки (Boards)

- `POST /boards?name={name}` - Створити дошку
- `GET /boards` - Отримати всі дошки

### Списки задач (Task Lists)

- `POST /lists?name={name}&boardId={boardId}` - Створити список задач
- `GET /lists/board/{boardId}` - Отримати списки задач для дошки

### Задачі (Tasks)

- `POST /tasks` - Створити задачу
  ```json
  {
    "title": "Task title",
    "description": "Task description",
    "listId": "list-id"
  }
  ```

- `GET /tasks/list/{listId}` - Отримати задачі для списку
- `PUT /tasks/{id}` - Оновити задачу
  ```json
  {
    "title": "Updated title",
    "description": "Updated description"
  }
  ```

- `DELETE /tasks/{id}` - Видалити задачу
- `POST /tasks/{id}/move` - Перемістити задачу
  ```json
  {
    "targetListId": "new-list-id",
    "newPosition": 1
  }
  ```

## 🧪 Тестування

### Запуск тестів

```bash
mvn test
```

### Покриття коду

Покриття коду тестами генерується через JaCoCo:

```bash
mvn clean test jacoco:report
```

Звіт буде доступний у `target/site/jacoco/index.html`

### Модульні тести

Проект містить модульні тести для:
- Сервісів (Service layer)
- Контролерів (Controller layer)
- Репозиторіїв (Repository layer)

## 📊 Якість коду

### Модель якості

Проект відповідає стандартам ISO/IEC 25010 та ISO/IEC 25019:2023. Детальна документація моделі якості доступна у файлі [docs/quality-model.md](docs/quality-model.md).

### Метрики якості

- **Покриття коду**: ≥ 80%
- **Цикломатична складність**: < 10 для методів
- **Дублювання коду**: < 3%
- **Технічний борг**: < 5%

### Інструменти аналізу

- **SonarQube** - статичний аналіз коду
- **JaCoCo** - покриття коду тестами
- **GitHub Actions** - автоматизація тестування та аналізу

## 🔍 Формальна верифікація

Проект містить формальну специфікацію в Alloy для верифікації обмежень системи. Файл специфікації: [docs/formal-specification.als](docs/formal-specification.als)

### Обмеження системи

- Кожна задача належить рівно одному списку
- Кожен список належить рівно одній дошці
- Позиції задач у списку унікальні
- Позиції задач невід'ємні

## 📐 UML Діаграми

Проект містить UML діаграми в PlantUML:

- [Діаграма випадків використання](docs/uml/use-case-diagram.puml)
- [Діаграма класів](docs/uml/class-diagram.puml)
- [Діаграми послідовності](docs/uml/sequence-diagram.puml)

Для перегляду діаграм використовуйте [PlantUML](https://plantuml.com/) або інтеграцію з IDE.

## 🔄 CI/CD

Проект використовує GitHub Actions для автоматизації:

- **Тестування** - автоматичний запуск тестів при push та pull request
- **Статичний аналіз** - перевірка коду через SonarQube
- **Збірка** - автоматична збірка артефактів
- **Код-рев'ю** - автоматичні перевірки перед злиттям

Конфігурація CI/CD: [.github/workflows/ci.yml](.github/workflows/ci.yml)

## 🌿 Git Flow

Проект використовує Git Flow для управління гілками:

- `main` - стабільна версія
- `develop` - розробка
- `feature/*` - нові функції
- `bugfix/*` - виправлення помилок
- `release/*` - підготовка до релізу

## 📝 Структура проекту

```
trello-my/
├── src/
│   ├── main/
│   │   ├── java/
│   │   │   └── org/trello/my/trellomy/
│   │   │       ├── contreller/     # REST контролери
│   │   │       ├── service/        # Бізнес-логіка
│   │   │       ├── repository/     # Доступ до даних
│   │   │       ├── model/          # Моделі даних
│   │   │       └── exception/      # Обробка винятків
│   │   └── resources/
│   │       ├── application.properties
│   │       └── static/
│   └── test/
│       └── java/                   # Тести
├── docs/
│   ├── quality-model.md            # Модель якості
│   ├── formal-specification.als    # Alloy специфікація
│   └── uml/                        # UML діаграми
├── .github/
│   └── workflows/
│       └── ci.yml                  # GitHub Actions
├── pom.xml                         # Maven конфігурація
├── sonar-project.properties        # SonarQube конфігурація
└── README.md                       # Документація
```

## 🎯 Очікувані результати

✅ Прототип додатку із CRUD-операціями для задач  
✅ Документована модель якості додатку  
✅ Верифікована формальна специфікація додатку  
✅ UML-діаграми, перевірені в PlantUML  
✅ Автоматизовані тести, статичний аналіз і код-рев'ю в GitHub Actions  
✅ Відкритий репозиторій на GitHub з комітами і Pull Request у гілку develop  

## 🤝 Внесок у проект

1. Створіть feature гілку від `develop`
2. Внесіть зміни
3. Створіть Pull Request у гілку `develop`
4. Переконайтеся, що всі тести проходять
5. Очікуйте код-рев'ю

## 📄 Ліцензія

Цей проект розроблений в навчальних цілях.

## 👤 Автор

Розроблено для навчального проєкту з контролю якості програмного забезпечення.

---

**Примітка**: Для використання SonarQube в CI/CD потрібно налаштувати секрети в GitHub:
- `SONAR_TOKEN` - токен SonarQube
- `SONAR_HOST_URL` - URL SonarQube сервера
- `SONAR_ORGANIZATION` - організація SonarQube

# trello-uni-taski
