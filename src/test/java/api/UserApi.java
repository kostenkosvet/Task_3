package api;

import dataObjects.User;
import io.qameta.allure.Step;
import io.restassured.response.Response;

import static io.restassured.RestAssured.given;

public class UserApi {
    private static final String BASE_URL = "https://stellarburgers.education-services.ru";

    private static final String REGISTER = "/api/auth/register";
    private static final String LOGIN = "/api/auth/login";
    private static final String DELETE = "/api/auth/user";

    @Step("Создание пользователя через API")
    public static Response createUser(User user) {
        return given()
                .baseUri(BASE_URL)
                .header("Content-type", "application/json")
                .body(user)
                .post(REGISTER);
    }

    @Step("Логин пользователя через API")
    public static String login(User user) {
        return given()
                .baseUri(BASE_URL)
                .header("Content-type", "application/json")
                .body(user)
                .post(LOGIN)
                .then()
                .extract()
                .path("accessToken");
    }

    @Step("Удаление пользователя")
    public static void deleteUser(String token) {
        if (token == null) return;

        given()
                .baseUri(BASE_URL)
                .header("Authorization", token)
                .delete(DELETE);
    }
}
