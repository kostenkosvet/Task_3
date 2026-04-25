package pages;

import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class RegisterPage extends BasePage {

    public final static String REGISTRATION_URL = "https://stellarburgers.education-services.ru/register";

    private final By nameInput = By.xpath("//div[label[contains(text(), 'Имя')]]/input[@name='name']");
    private final By emailInput = By.xpath("//div[label[contains(text(), 'Email')]]/input[@name='name']");
    private final By passwordInput = By.xpath("//input[@name='Пароль']");

    private final By registerButton = By.xpath("//button[text()='Зарегистрироваться']");

    private final By loginLink = By.xpath("//a[text()='Войти']");

    private final By passwordError = By.xpath("//p[contains(@class,'input__error')]");

    private final By title = By.xpath("//h2[text()='Регистрация']");

    public RegisterPage(WebDriver driver) {
        super(driver);
    }

    @Step("Ввести имя")
    public void setName(String name) {
        driver.findElement(nameInput).sendKeys(name);
    }

    @Step("Ввести email")
    public void setEmail(String email) {
        driver.findElement(emailInput).sendKeys(email);
    }

    @Step("Ввести пароль")
    public void setPassword(String password) {
        driver.findElement(passwordInput).sendKeys(password);
    }

    @Step("Клик по кнопке регистрации")
    public void clickRegisterButton() {
        driver.findElement(registerButton).click();
    }

    @Step("Зарегистрировать пользователя")
    public void register(String name, String email, String password) {
        setName(name);
        setEmail(email);
        setPassword(password);
        clickRegisterButton();
    }

    @Step("Перейти на страницу логина")
    public void clickLoginLink() {
        driver.findElement(loginLink).click();
    }

    @Step("Получить текст ошибки пароля")
    public String getPasswordErrorText() {
        return driver.findElement(passwordError).getText();
    }

    @Step("Получить текст заголовка страницы")
    public boolean isOpened() {
        return driver.findElement(title).isDisplayed();
    }
}
