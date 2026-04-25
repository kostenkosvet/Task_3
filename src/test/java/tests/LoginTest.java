package tests;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import pages.*;

import static api.UserApi.createUser;
import static dataObjects.User.setRandomUser;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static pages.LoginPage.LOGIN_URL;
import static pages.RegisterPage.REGISTRATION_URL;

public class LoginTest extends BaseTest{

    @Test
    @DisplayName("Вход по кнопке 'Войти в аккаунт'")
    public void shouldLoginFromMainPage() {

        HomePage homePage = new HomePage(driver);
        LoginPage loginPage = new LoginPage(driver);

        super.user = setRandomUser();
        createUser(user);

        homePage.clickLoginButton();
        loginPage.login(user.getEmail(), user.getPassword());

        assertTrue(homePage.isCreateOrderVisible());
    }


    @Test
    @DisplayName("Вход через 'Личный кабинет'")
    public void shouldLoginFromPersonalAccount() {

        BasePage basePage = new BasePage(driver);
        HomePage homePage = new HomePage(driver);
        LoginPage loginPage = new LoginPage(driver);

        super.user = setRandomUser();
        createUser(user);

        basePage.clickPersonalAccount();
        loginPage.login(user.getEmail(), user.getPassword());

        assertTrue(homePage.isCreateOrderVisible());
    }


    @Test
    @DisplayName("Вход через форму регистрации")
    public void shouldLoginFromRegisterPage() {

        HomePage homePage = new HomePage(driver);
        LoginPage loginPage = new LoginPage(driver);
        RegisterPage registerPage = new RegisterPage(driver);

        super.user = setRandomUser();
        createUser(user);

        driver.get(REGISTRATION_URL);

        registerPage.clickLoginLink();

        loginPage.login(user.getEmail(), user.getPassword());

        assertTrue(homePage.isCreateOrderVisible());
    }

    @Test
    @DisplayName("Вход через форму восстановления пароля")
    public void shouldLoginFromForgotPassword() {

        HomePage homePage = new HomePage(driver);
        LoginPage loginPage = new LoginPage(driver);
        ForgotPasswordPage forgotPasswordPage = new ForgotPasswordPage(driver);

        super.user = setRandomUser();
        createUser(user);

        driver.get(LOGIN_URL);

        loginPage.clickForgotPassword();
        forgotPasswordPage.clickLoginLink();

        loginPage.login(user.getEmail(), user.getPassword());

        assertTrue(homePage.isCreateOrderVisible());
    }
}
