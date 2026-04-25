package utils;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;

public class DriverFactory {

    public static WebDriver setBrowserName(Browser browser) {

        switch (browser) {
            case CHROME:
                ChromeOptions chromeOptions = new ChromeOptions();
                //chromeOptions.addArguments("--no-sandbox", "--headless", "--disable-dev-shm-usage");
                return new ChromeDriver(chromeOptions);
            case YANDEX:
                ChromeOptions yandexOptions = new ChromeOptions();
                String path = System.getProperty("yandex.binary");

                if (path == null) {
                    path = System.getProperty("user.home") +
                            "\\AppData\\Local\\Yandex\\YandexBrowser\\Application\\browser.exe";
                }

                yandexOptions.setBinary(path);

                return new ChromeDriver(yandexOptions);
            default:
                System.out.println("Wrong browser name");
                return null;
        }

    }
}
