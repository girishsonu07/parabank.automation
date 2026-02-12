package utils;

import base.BaseClass;
import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.edge.EdgeOptions;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

import java.time.Duration;

public class DriverFactory {

    public static WebDriver initDriver() {
        String browser = ConfigReader.getOptional("browser", "chrome").toLowerCase();
        boolean headless = ConfigReader.getBool("headless", false);
        int implicitSec = ConfigReader.getInt("implicitWaitSeconds", 3);

        WebDriver driver;

        switch (browser) {
            case "edge":
                WebDriverManager.edgedriver().setup();
                EdgeOptions eOpt = new EdgeOptions();
                if (headless) eOpt.addArguments("--headless=new");
                driver = new EdgeDriver(eOpt);
                break;

            case "chrome":
            default:
                WebDriverManager.chromedriver().setup();
                ChromeOptions cOpt = new ChromeOptions();
                cOpt.addArguments("--start-maximized");
                if (headless) cOpt.addArguments("--headless=new");
                driver = new ChromeDriver(cOpt);
                break;
        }

        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(implicitSec));
        try { driver.manage().window().maximize(); } catch (Exception ignored) {}

        BaseClass.setDriver(driver);
        return driver;
    }

    public static void quitDriver() {
        WebDriver driver = BaseClass.getDriver();
        if (driver != null) {
            driver.quit();
            BaseClass.unload();
        }
    }
}