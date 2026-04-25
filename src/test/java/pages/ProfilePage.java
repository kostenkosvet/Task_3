package pages;

import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class ProfilePage extends BasePage{

    private final By profileTitle = By.xpath("//li/a[text()='Профиль']");

    private final By nameInput = By.xpath("//input[@name='Name']");
    private final By emailInput = By.xpath("//div[label[contains(text(), 'Логин')]]/input[@name='name']");

    private final By logoutButton = By.xpath("//button[text()='Выход']");

    public ProfilePage(WebDriver driver) {
        super(driver);
    }

    @Step("Проверка что открыта страница профиля")
    public boolean isProfileOpened() {
        return driver.findElement(profileTitle).isDisplayed();
    }

    @Step("Получить имя пользователя")
    public String getName() {
        return driver.findElement(nameInput).getDomProperty("value");
    }

    @Step("Получить email пользователя")
    public String getEmail() {
        return driver.findElement(emailInput).getDomProperty("value");
    }

    @Step("Клик по кнопке 'Выход'")
    public void clickLogout() {
        driver.findElement(logoutButton).click();
    }
}
