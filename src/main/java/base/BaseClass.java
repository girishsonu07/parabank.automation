package base;

import org.openqa.selenium.WebDriver;

public class BaseClass {

    private static final ThreadLocal<WebDriver> TL_DRIVER = new ThreadLocal<>();

    public static WebDriver getDriver() {
        return TL_DRIVER.get();
    }

    public static void setDriver(WebDriver driver) {
        TL_DRIVER.set(driver);
    }

    public static void unload() {
        TL_DRIVER.remove();
    }
}