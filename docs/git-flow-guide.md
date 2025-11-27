# Git Flow Guide

Цей проект використовує Git Flow для управління гілками розробки.

## Основні гілки

- **main** - стабільна версія, готова до продакшену
- **develop** - гілка розробки, куди зливаються всі зміни

## Типи гілок

### Feature гілки (feature/*)

Використовуються для розробки нових функцій.

**Створення:**
```bash
git checkout develop
git pull origin develop
git checkout -b feature/new-feature
```

**Завершення:**
```bash
git checkout develop
git merge --no-ff feature/new-feature
git branch -d feature/new-feature
git push origin develop
```

### Bugfix гілки (bugfix/*)

Використовуються для виправлення помилок у develop гілці.

**Створення:**
```bash
git checkout develop
git pull origin develop
git checkout -b bugfix/fix-description
```

**Завершення:**
```bash
git checkout develop
git merge --no-ff bugfix/fix-description
git branch -d bugfix/fix-description
git push origin develop
```

### Release гілки (release/*)

Використовуються для підготовки нового релізу.

**Створення:**
```bash
git checkout develop
git pull origin develop
git checkout -b release/1.0.0
```

**Завершення:**
```bash
git checkout main
git merge --no-ff release/1.0.0
git tag -a v1.0.0 -m "Release version 1.0.0"
git checkout develop
git merge --no-ff release/1.0.0
git branch -d release/1.0.0
git push origin main --tags
git push origin develop
```

## Pull Request процес

1. Створіть feature/bugfix гілку від `develop`
2. Внесіть зміни та закомітьте їх
3. Створіть Pull Request у гілку `develop`
4. Переконайтеся, що:
   - Всі тести проходять
   - CI/CD pipeline успішний
   - Код відповідає стандартам якості
5. Очікуйте код-рев'ю
6. Після схвалення злийте PR

## Коміти

Використовуйте зрозумілі повідомлення комітів:

```
feat: додано нову функцію створення задачі
fix: виправлено помилку при переміщенні задачі
docs: оновлено документацію
test: додано тести для TaskService
refactor: рефакторинг коду сервісів
```

## Правила

- Ніколи не комітьте безпосередньо в `main` або `develop`
- Завжди створюйте Pull Request для злиття змін
- Переконайтеся, що всі тести проходять перед створенням PR
- Оновлюйте документацію при додаванні нових функцій

