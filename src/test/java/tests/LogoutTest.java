package tests;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import pages.BasePage;
import pages.HomePage;
import pages.LoginPage;
import pages.ProfilePage;

import static api.UserApi.createUser;
import static dataObjects.User.setRandomUser;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static pages.LoginPage.LOGIN_URL;

public class LogoutTest extends BaseTest{

    @Test
    @DisplayName("Выход из аккаунта через личный кабинет")
    public void shouldLogoutFromProfile() {

        BasePage basePage = new BasePage(driver);
        LoginPage loginPage = new LoginPage(driver);
        ProfilePage profilePage = new ProfilePage(driver);

        super.user = setRandomUser();
        createUser(user);

        driver.get(LOGIN_URL);

        loginPage.login(user.getEmail(), user.getPassword());

        basePage.clickPersonalAccount();

        profilePage.clickLogout();

        assertTrue(loginPage.isLoginPageOpened(),
                "После выхода должна открыться страница логина");
    }
}
