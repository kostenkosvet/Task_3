package tests;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import pages.LoginPage;
import pages.RegisterPage;

import static dataObjects.User.setRandomUser;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static pages.RegisterPage.REGISTRATION_URL;

public class RegistrationTest extends BaseTest{

    @Test
    @DisplayName("Успешная регистрация пользователя")
    public void shouldRegisterSuccessfully() {

        driver.get(REGISTRATION_URL);

        RegisterPage registerPage = new RegisterPage(driver);
        LoginPage loginPage = new LoginPage(driver);

        super.user = setRandomUser();

        registerPage.register(user.getName(), user.getEmail(), user.getPassword());

        assertTrue(loginPage.isLoginPageOpened(),
                "После регистрации должна открыться страница логина");
    }

    @Test
    @DisplayName("Ошибка при коротком пароле")
    public void shouldShowErrorForShortPassword() {

        driver.get(REGISTRATION_URL);

        RegisterPage registerPage = new RegisterPage(driver);

        String unique = String.valueOf(System.currentTimeMillis());

        registerPage.register(
                "User" + unique,
                "user" + unique + "@test.com",
                "123"
        );

        assertEquals(
                "Некорректный пароль",
                registerPage.getPasswordErrorText()
        );
    }
}
