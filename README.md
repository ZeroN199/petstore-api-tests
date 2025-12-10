🐾 Petstore API Tests

Пример проекта автотестов для Petstore API
 на Java с использованием JUnit 5 и RestAssured. Проект содержит функциональные тесты для основных операций с сущностью Pet: создание (Create 🆕), получение по ID (Get 🔍), обновление (Update ✏️) и удаление (Delete 🗑️). Тесты можно запускать все вместе или по отдельности.

🛠 Стек

Java 21, JUnit 5, RestAssured, Maven

▶️ Запуск

Запустите все тесты:
mvn test

Запуск конкретных тестов:

- Создание питомца:  
mvn test -Dtest=PetTests#testCreatePet  

- Получение питомца по ID:  
mvn test -Dtest=PetTests#testGetPetById  

- Обновление питомца:  
mvn test -Dtest=PetTests#testUpdatePet  

- Удаление питомца:  
mvn test -Dtest=PetTests#testDeletePet
