# Test Task: Text correction service (Spring Boot + PostgreSQL + Yandex Speller)

## Что это

Сервис принимает текст и язык, создаёт задачу на исправление орфографии и возвращает id.
Дальше по id можно получить статус и результат (исправленный текст) или ошибку.

## Как запустить

Требования: установлен Docker + Docker Compose.

1. Клонировать репозиторий:
   git clone [https://github.com/AlexejGomozov/test-task.git](https://github.com/AlexejGomozov/test-task.git)
   cd test-task

2. Поднять PostgreSQL и приложение одной командой:
   docker compose up --build

После запуска приложение доступно на:
[http://localhost:8080](http://localhost:8080)

PostgreSQL поднимается в контейнере:
host: localhost
port: 5432
db/user/password: eft / eft / eft

## API

1. Создать задачу
   POST /tasks

Пример:
curl -X POST [http://localhost:8080/tasks](http://localhost:8080/tasks) -H "Content-Type: application/json" -d '{"language":"EN","text":"Helo wrld"}'

Ответ:
{"id":"<uuid>"}

Валидация:
текст должен быть минимум 3 символа и содержать хотя бы одну букву.

2. Получить задачу по id
   GET /tasks/{id}

Пример:
curl [http://localhost:8080/tasks/](http://localhost:8080/tasks/)<uuid>

Ответ (пример DONE):
{"id":"<uuid>","status":"DONE","correctedText":"Hello world","errorMessage":null}

Статусы:
NEW — задача создана и ждёт обработки
PROCESSING — задача обрабатывается
DONE — обработка завершена, заполнен correctedText
ERROR — при обработке ошибка, заполнен errorMessage

## Как происходит обработка

Планировщик (scheduler) каждые ~2 секунды берёт до 10 задач со статусом NEW, отправляет текст в Yandex Speller (checkTexts), применяет исправления (берётся первый вариант исправления), сохраняет результат и переводит задачу в DONE.
Если произошла ошибка — статус ERROR и сохраняется сообщение.
Если текст длиннее 10 000 символов — он режется на части (chunks) и отправляется в Speller пачкой.
Перед вызовом API всегда включаются опции FIND_REPEAT_WORDS и IGNORE_CAPITALIZATION, а IGNORE_DIGITS и IGNORE_URLS добавляются автоматически, если в тексте есть цифры или URL.

## Формат ошибок

Ошибки возвращаются в JSON формате:
errorMessage — описание
errorCode — внутренний код
timestamp — время
path — путь запроса

Пример 400 (валидация):
curl -X POST [http://localhost:8080/tasks](http://localhost:8080/tasks) -H "Content-Type: application/json" -d '{"language":"EN","text":"12"}'

Пример ответа:
{"errorMessage":"Text must be at least 3 characters and contain at least one letter","errorCode":40001,"timestamp":"<timestamp>","path":"/tasks"}

Пример 404:
curl [http://localhost:8080/tasks/00000000-0000-0000-0000-000000000000](http://localhost:8080/tasks/00000000-0000-0000-0000-000000000000)

## Тесты

Запуск тестов локально:
mvn test

Набор юнит‑тестов покрывает:
- разбиение текста на части (`TextChunkerTest`);
- вычисление опций для Yandex Speller (`YandexSpellerOptionsTest`);
- применение исправлений, включая обработку краевых случаев (`SpellerCorrectionApplierTest`);
- REST‑контроллер (`TaskControllerTest`).
