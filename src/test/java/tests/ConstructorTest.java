package tests;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import pages.HomePage;

import static org.junit.jupiter.api.Assertions.assertTrue;

public class ConstructorTest extends BaseTest {

    @Test
    @DisplayName("Переход к разделу 'Булки'")
    public void shouldSwitchToBuns() {

        HomePage homePage = new HomePage(driver);

        homePage.clickSaucesTab();
        homePage.clickBunsTab();

        assertTrue(homePage.isBunsActive());
        assertTrue(homePage.isBunsSectionVisible());
    }

    @Test
    @DisplayName("Переход к разделу 'Соусы'")
    public void shouldSwitchToSauces() {

        HomePage homePage = new HomePage(driver);

        homePage.clickSaucesTab();

        assertTrue(homePage.isSaucesActive());
        assertTrue(homePage.isSaucesSectionVisible());
    }

    @Test
    @DisplayName("Переход к разделу 'Начинки'")
    public void shouldSwitchToFillings() {

        HomePage homePage = new HomePage(driver);

        homePage.clickFillingsTab();

        assertTrue(homePage.isFillingsActive());
        assertTrue(homePage.isFillingsSectionVisible());
    }

}
