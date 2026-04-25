package pages;

import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class BasePage {
    protected WebDriver driver;

    //  логотип Stellar Burgers
    private final By stellarBurgerLogo = By.xpath("//div[contains(@class,'AppHeader_header__logo')]");

    //  кнопка "Конструктор"
    private final By constructorButton = By.xpath("//p[text()='Конструктор']");

    //  кнопка "Лента заказов"
    private final By orderFeedButton = By.xpath("//p[text()='Лента заказов']");

    //  кнопка "Личный кабинет"
    private final By personalAccountButton = By.xpath("//p[text()='Личный Кабинет']");

    public BasePage(WebDriver driver) {
        this.driver = driver;
    }

    @Step("Клик по логотипу Stellar Burgers")
    public void clickLogo() {
        driver.findElement(stellarBurgerLogo).click();
    }

    @Step("Клик по 'Конструктор'")
    public void clickConstructor() {
        driver.findElement(constructorButton).click();
    }

    @Step("Клик по 'Лента заказов'")
    public void clickOrderFeed() {
        driver.findElement(orderFeedButton).click();
    }

    @Step("Клик по 'Личный кабинет'")
    public void clickPersonalAccount() {
        driver.findElement(personalAccountButton).click();
    }

}
