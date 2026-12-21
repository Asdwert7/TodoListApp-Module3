<div align="center">

# ✓ TodoList

**Учебное Android-приложение на Kotlin и Jetpack Compose**

Модуль 3 · Clean Architecture · MVVM · Navigation Compose

</div>

## О проекте

TodoList показывает задачи из локального JSON, позволяет отметить выполнение и открыть подробную информацию о задаче. Проект создан для практических заданий 7–8; листинги заданий 1–6 сохранены отдельно в [`examples/`](examples/).

### Возможности

- Список задач и переключение статуса выполнения.
- Экран подробной информации и возврат к списку.
- Начальные данные из [`todos.json`](app/src/main/assets/todos.json).
- Состояние экрана во ViewModel с использованием StateFlow.

Статусы хранятся в памяти репозитория и сбрасываются после перезапуска приложения.

## Архитектура

```text
app/src/main/java/com/example/todolist/
├── data/          JSON, DTO и реализация репозитория
├── domain/        модели, интерфейс репозитория и use cases
├── presentation/  ViewModel, экраны и компоненты Compose
└── navigation/    маршруты списка и деталей
```

Используются Kotlin, Jetpack Compose, Material 3, ViewModel, Coroutines, Navigation Compose и Gson.

## Запуск

1. Откройте корневую папку проекта в Android Studio.
2. Установите Android SDK, необходимый для сборки проекта, и дождитесь синхронизации Gradle. Для текущей конфигурации указаны `compileSdk 36` и `minSdk 26`.
3. Запустите конфигурацию `app` на эмуляторе или устройстве с Android 8.0 и новее.

## Тестирование

Два локальных unit-теста проверяют получение трёх задач и переключение статуса. Три инструментальных UI-теста проверяют отображение задач, работу чекбокса и переход к деталям с возвратом.

```bash
./gradlew testDebugUnitTest
./gradlew connectedDebugAndroidTest
```

Для UI-тестов требуется запущенный эмулятор или подключённое устройство. Источники тестов: [`test`](app/src/test/) и [`androidTest`](app/src/androidTest/).

## Практические задания

| № | Тема |
|---|---|
| 1 | LazyColumn и карточки |
| 2 | Тема Material 3, шрифты и формы |
| 3 | Жизненный цикл Activity |
| 4 | Состояние экрана и ViewModel |
| 5 | Navigation Compose |
| 6 | Адаптивный интерфейс |
| 7 | TodoList: Clean Architecture и MVVM |
| 8 | Unit- и UI-тестирование |

Первые шесть заданий представлены листингами из отчёта, а не самостоятельными Gradle-проектами.
