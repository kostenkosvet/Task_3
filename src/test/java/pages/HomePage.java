package pages;

import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class HomePage extends BasePage {

    private final By createOrderButton = By.xpath("//button[text()='Оформить заказ']");

    private final By loginButton = By.xpath("//button[text()='Войти в аккаунт']");

    private final By constructorTitle = By.xpath("//h1[text()='Соберите бургер']");

    private final By bunsTab = By.xpath("//div[span[text()='Булки']]");
    private final By saucesTab = By.xpath("//div[span[text()='Соусы']]");
    private final By fillingsTab = By.xpath("//div[span[text()='Начинки']]");

    private final By bunsSection = By.xpath("//h2[text()='Булки']");
    private final By saucesSection = By.xpath("//h2[text()='Соусы']");
    private final By fillingsSection = By.xpath("//h2[text()='Начинки']");

    public HomePage(WebDriver driver) {
        super(driver);
    }

    @Step("Проверить что отображается кнопка Оформить заказ")
    public boolean isCreateOrderVisible() {
        return driver.findElement(createOrderButton).isDisplayed();
    }

    @Step("Клик по кнопке 'Войти в аккаунт'")
    public void clickLoginButton() {
        driver.findElement(loginButton).click();
    }

    @Step("Проверить что отображается Конструктор бургеров")
    public boolean isConstructorVisible() {
        return driver.findElement(constructorTitle).isDisplayed();
    }

    @Step("Клик по вкладке Булки")
    public void clickBunsTab() {
        driver.findElement(bunsTab).click();
    }

    @Step("Клик по вкладке Соусы")
    public void clickSaucesTab() {
        driver.findElement(saucesTab).click();
    }

    @Step("Клик по вкладке Начинки")
    public void clickFillingsTab() {
        driver.findElement(fillingsTab).click();
    }

    // 🔥 Проверка активной вкладки
    @Step("Проверить что вкладка Булки активна")
    public boolean isBunsActive() {
        return driver.findElement(bunsTab).getAttribute("class").contains("current");
    }

    @Step("Проверить что вкладка Соусы активна")
    public boolean isSaucesActive() {
        return driver.findElement(saucesTab).getAttribute("class").contains("current");
    }

    @Step("Проверить что вкладка Начинки активна")
    public boolean isFillingsActive() {
        return driver.findElement(fillingsTab).getAttribute("class").contains("current");
    }

    @Step("Проверить что отображается секция Булки")
    public boolean isBunsSectionVisible() {
        return isElementInViewport(bunsSection);
    }

    @Step("Проверить что отображается секция Соусы")
    public boolean isSaucesSectionVisible() {
        return isElementInViewport(saucesSection);
    }

    @Step("Проверить что отображается секция Начинки")
    public boolean isFillingsSectionVisible() {
        return isElementInViewport(fillingsSection);
    }

    private boolean isElementInViewport(By locator) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));

        return wait.until(driver -> {
            WebElement element = driver.findElement(locator);

            return (Boolean) ((JavascriptExecutor) driver)
                    .executeScript("var rect = arguments[0].getBoundingClientRect();"
                                    + "return ("
                                    + "rect.top >= 0 && rect.bottom <= window.innerHeight"
                                    + ");",
                            element);
        });
    }
}
