package pages;

import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class ForgotPasswordPage extends BasePage {

    private final By emailInput = By.xpath("//input[@name='name']");

    private final By restoreButton = By.xpath("//button[text()='Восстановить']");

    private final By loginLink = By.xpath("//a[text()='Войти']");

    private final By title = By.xpath("//h2[text()='Восстановление пароля']");

    public ForgotPasswordPage(WebDriver driver) {
        super(driver);
    }

    @Step("Проверка что открыта страница восстановления пароля")
    public boolean isPageOpened() {
        return driver.findElement(title).isDisplayed();
    }

    @Step("Ввести email")
    public void setEmail(String email) {
        driver.findElement(emailInput).sendKeys(email);
    }

    @Step("Клик по кнопке 'Восстановить'")
    public void clickRestoreButton() {
        driver.findElement(restoreButton).click();
    }

    @Step("Восстановить пароль")
    public void restorePassword(String email) {
        setEmail(email);
        clickRestoreButton();
    }

    @Step("Перейти на страницу логина")
    public void clickLoginLink() {
        driver.findElement(loginLink).click();
    }
}
