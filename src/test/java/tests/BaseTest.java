package tests;

import dataObjects.User;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.openqa.selenium.WebDriver;
import utils.Browser;
import utils.DriverFactory;

import java.time.Duration;

import static api.UserApi.deleteUser;
import static api.UserApi.login;

public class BaseTest {

    protected WebDriver driver;
    private final String BASE_URL = "https://stellarburgers.education-services.ru/";

    public User user;

    @BeforeEach
    void startUp() {
        driver = DriverFactory.setBrowserName(Browser.CHROME);
//        driver = BrowserConfig.setBrowserName(Browser.YANDEX);

        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
        driver.manage().window().maximize();

        driver.get(BASE_URL);
    }

    WebDriver getDriver() {
        return driver;
    }

    @AfterEach
    void teardown() {
        driver.quit();

        if (user != null) {
            String token = login(user);
            if (token != null) {
                deleteUser(token);
            }
        }
    }
}
