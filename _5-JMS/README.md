**Реализовать микросервис(notification-service) для отправки сообщения на почту при удалении или добавлении пользователя.**

- **Использовать необходимые модули spring и kafka.**
- **При удалении или создании юзера приложение, реализованное до этого(user-service), должно отправлять сообщение в kafka, в котором содержится информация об операции(удаление или создание) и email юзера.**
- **Новый микросервис(notification-service) должен получить сообщение из kafka и отправить сообщение на почту юзера в зависимости от операции: удаление - Здравствуйте! Ваш аккаунт был удалён. Создание - Здравствуйте! Ваш аккаунт на сайте ваш сайт был успешно создан.**
- **Также отдельно добавить API, которая будет отправлять сообщение на почту(почти тот же функционал, что и через кафку).**
- **Написать интеграционные тесты для проверки отправки сообщения на почту.**

$\color{red}{\textsf{Переход к notification-service: }}$ [notification-service](https://github.com/ISilentI/aston-workspace/tree/main/_5-JMS-notification-service)

$\color{red}{\textsf{Переход к backend: }}$ [backend](src/main/java/org/example/_5jms)

# 1. Проверка существующих записей в БД:
![1](src/main/resources/content/1.PNG)
# 2. Проверка отработки Application:
![2](src/main/resources/content/2.PNG)
# 3. Проверка отправки сообщения об удалении аккаунта (до внесения изменений в конфигурацию):
![3](src/main/resources/content/3.PNG)
# 4. Проверка запроса GET (Postman):
![4](src/main/resources/content/4.PNG)
# 5. Проверка записей в Kafka:
![5](src/main/resources/content/5.PNG)
# 6. Проверка доставки сообщения в Mailpit:
![6](src/main/resources/content/6.PNG)
# 7. Проверка записей в Kafka:
![7](src/main/resources/content/7.PNG)
# 8. Проверка интеграционных тестов:
![8](src/main/resources/content/8.PNG)


#
