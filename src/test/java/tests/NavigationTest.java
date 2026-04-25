package tests;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import pages.BasePage;
import pages.HomePage;
import pages.LoginPage;

import static api.UserApi.createUser;
import static dataObjects.User.setRandomUser;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static pages.LoginPage.LOGIN_URL;

public class NavigationTest extends BaseTest{

    @Test
    @DisplayName("Переход из личного кабинета в конструктор по кнопке")
    public void shouldGoToConstructorFromProfileByButton() {

        BasePage basePage = new BasePage(driver);
        HomePage homePage = new HomePage(driver);
        LoginPage loginPage = new LoginPage(driver);

        super.user = setRandomUser();
        createUser(user);

        driver.get(LOGIN_URL);

        loginPage.login(user.getEmail(), user.getPassword());

        basePage.clickPersonalAccount();

        basePage.clickConstructor();

        assertTrue(homePage.isConstructorVisible(),
                "Должен открыться конструктор");
    }

    @Test
    @DisplayName("Переход из личного кабинета в конструктор по логотипу")
    public void shouldGoToConstructorFromProfileByLogo() {

        BasePage basePage = new BasePage(driver);
        HomePage homePage = new HomePage(driver);
        LoginPage loginPage = new LoginPage(driver);

        super.user = setRandomUser();
        createUser(user);

        driver.get(LOGIN_URL);

        loginPage.login(user.getEmail(), user.getPassword());

        basePage.clickPersonalAccount();

        basePage.clickLogo();

        assertTrue(homePage.isConstructorVisible(),
                "Должен открыться конструктор");
    }
}
