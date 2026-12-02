package ru.netology.api_automation_ci_postman_echo;

import org.junit.jupiter.api.Test;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.equalTo;

class PostmanEchoTest {

    @Test
    void shouldReturnSentData() {
        // Given - When - Then
        // Предусловия
        given()
                .baseUri("https://postman-echo.com")
                .body("some data")
                // Выполняемые действия
                .when()
                .log().all()
                .post("/post")
                // Проверки
                .then()
                .log().all()
                .statusCode(200)
                .body("data", equalTo("some data"));
    }
}

