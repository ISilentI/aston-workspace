**Добавить в user-service поддержку Spring и разработать API, которое позволит управлять данными.**
- **Использовать необходимые модули spring(boot, web, data etc).**
- **Реализовать api для получения, создания, обновления и удаления юзера. Важно, entity не должен возвращаться из контроллера, необходимо использовать dto.**
- **Заменить Hibernate на Spring data JPA.**
- **Написать тесты для API (можно делать это при помощи mockMvc или других средств).**

$\color{red}{\textsf{ПЕРЕХОД  К BACKEND: }}$ [backend](src/main/java/org/example/_4springinit)

$\color{red}{\textsf{ПЕРЕХОД  К TESTS: }}$ [tests](src/test/java/org/example/_4springinit)

# 1. Первоначальная инициализация зависимостей Spring Boot:
![1](src/main/resources/content/1.PNG)
# 2. Запуск Application:
![2](src/main/resources/content/2.PNG)
# 3. Проверка запроса GET (напрямую через браузер):
![3](src/main/resources/content/3.PNG)
# 4. Проверка запроса GET (Postman):
![4](src/main/resources/content/4.PNG)
# 5. Проверка запроса POST (Postman):
![5](src/main/resources/content/5.PNG)
# 6. Проверка запроса PUT (Postman):
![6](src/main/resources/content/6.PNG)
# 7. Проверка успешного внесения нового пользователя в БД (Postman):
![7](src/main/resources/content/7.PNG)
# 8. Проверка запроса DELETE (Postman):
![8](src/main/resources/content/8.PNG)
# 9. Проверка интеграционных тестов (API):
![9](src/main/resources/content/9.PNG)
# 10. Проверка юнит-тестов контроллера (MocMvc):
![10](src/main/resources/content/10.PNG)
# 11. Конфигурация приложения:
![11](src/main/resources/content/11.PNG)


#
