package utils;

import base.BaseClass;
import org.openqa.selenium.*;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.*;

import java.time.Duration;
import java.util.List;
import java.util.function.Function;

public class WaitUtils {

    private static final int DEFAULT_TIMEOUT = 25;
    private static final int DEFAULT_POLL_MS = 300;

    private static WebDriver driver() {
        WebDriver d = BaseClass.getDriver();
        if (d == null) {
            throw new IllegalStateException(
                    "Driver is NULL. BaseClass.getDriver() returned null. " +
                    "Make sure DriverFactory.initDriver() runs in @Before hook."
            );
        }
        return d;
    }

    private static int timeoutSeconds() {
        try {
            return ConfigReader.getInt("timeoutSeconds", DEFAULT_TIMEOUT);
        } catch (Throwable t) {
            return DEFAULT_TIMEOUT; // if config.properties missing or ConfigReader fails
        }
    }

    private static WebDriverWait waitObj() {
        WebDriverWait wait = new WebDriverWait(driver(), Duration.ofSeconds(timeoutSeconds()));
        wait.pollingEvery(Duration.ofMillis(DEFAULT_POLL_MS));
        wait.ignoring(NoSuchElementException.class);
        wait.ignoring(StaleElementReferenceException.class);
        return wait;
    }

    private static WebDriverWait waitObj(int seconds) {
        WebDriverWait wait = new WebDriverWait(driver(), Duration.ofSeconds(seconds));
        wait.pollingEvery(Duration.ofMillis(DEFAULT_POLL_MS));
        wait.ignoring(NoSuchElementException.class);
        wait.ignoring(StaleElementReferenceException.class);
        return wait;
    }

    // -------------------------
    // Core waits (stable)
    // -------------------------

    public static WebElement presence(By locator) {
        return waitObj().until(ExpectedConditions.presenceOfElementLocated(locator));
    }

    public static WebElement visible(By locator) {
        return waitObj().until(ExpectedConditions.visibilityOfElementLocated(locator));
    }

    public static WebElement clickable(By locator) {
        return waitObj().until(ExpectedConditions.elementToBeClickable(locator));
    }

    // -------------------------
    // Safe Actions
    // -------------------------

    public static void click(By locator) {
        safeClick(locator);
    }

    public static void safeClick(By locator) {
        WebDriver d = driver();
        RuntimeException last = null;

        for (int i = 0; i < 3; i++) {
            try {
                WebElement el = clickable(locator);
                scrollIntoView(el);

                try {
                    el.click();
                } catch (ElementClickInterceptedException e) {
                    // try JS click as fallback
                    jsClick(el);
                }
                return;
            } catch (StaleElementReferenceException | ElementClickInterceptedException | TimeoutException e) {
                last = new RuntimeException("Click failed for locator: " + locator, e);
                sleep(250);
            }
        }
        throw last != null ? last : new RuntimeException("Click failed for locator: " + locator);
    }

    public static void type(By locator, String text) {
        clearAndType(locator, text);
    }

    public static void clearAndType(By locator, String text) {
        WebElement el = visible(locator);
        scrollIntoView(el);

        try {
            el.clear();
        } catch (InvalidElementStateException ignored) {
            // Some inputs don’t allow clear() properly
        }

        if (text != null) {
            el.sendKeys(text);
        }
    }

    public static void clear(By locator) {
        WebElement el = visible(locator);
        scrollIntoView(el);
        el.clear();
    }

    public static void pressEnter(By locator) {
        WebElement el = visible(locator);
        el.sendKeys(Keys.ENTER);
    }

    // -------------------------
    // Reads + checks (non-breaking)
    // -------------------------

    /**
     * Quick visibility check. Uses SHORT wait to avoid flakiness and slowness.
     */
    public static boolean isVisible(By locator) {
        return isVisible(locator, 2);
    }

    public static boolean isVisible(By locator, int seconds) {
        try {
            return waitObj(seconds).until(d -> {
                try {
                    WebElement el = d.findElement(locator);
                    return el.isDisplayed();
                } catch (NoSuchElementException | StaleElementReferenceException e) {
                    return false;
                }
            });
        } catch (TimeoutException e) {
            return false;
        }
    }

    public static boolean isPresent(By locator) {
        try {
            List<WebElement> els = driver().findElements(locator);
            return els != null && !els.isEmpty();
        } catch (Exception e) {
            return false;
        }
    }

    public static String getText(By locator) {
        try {
            WebElement el = visible(locator);
            return el.getText().trim();
        } catch (Exception e) {
            // fallback: if it is present but not "visible" enough
            try {
                WebElement el = driver().findElement(locator);
                return el.getText().trim();
            } catch (Exception ignored) {
                return "";
            }
        }
    }

    public static String getTextIfPresent(By locator) {
        try {
            if (!isPresent(locator)) return "";
            return driver().findElement(locator).getText().trim();
        } catch (Exception e) {
            return "";
        }
    }

    // -------------------------
    // Flexible waits (useful for TransferFunds/Registration)
    // -------------------------

    /** waits until ANY ONE of the locators becomes visible */
    public static void anyVisible(By... locators) {
        waitObj().until(d -> {
            for (By b : locators) {
                try {
                    WebElement el = d.findElement(b);
                    if (el.isDisplayed()) return true;
                } catch (Exception ignored) {}
            }
            return false;
        });
    }

    /** Custom wait condition (keeps your existing pattern working) */
    public static <T> T until(Function<WebDriver, T> condition) {
        return waitObj().until(condition);
    }

    /** Alias to match your older naming from other pages */
    public static void untilDriverWait(Function<WebDriver, Boolean> condition) {
        waitObj().until(condition::apply);
    }

    // -------------------------
    // Helpers
    // -------------------------

    private static void scrollIntoView(WebElement el) {
        try {
            ((JavascriptExecutor) driver()).executeScript(
                    "arguments[0].scrollIntoView({block:'center', inline:'nearest'});", el);
        } catch (Exception ignored) {}
    }

    private static void jsClick(WebElement el) {
        ((JavascriptExecutor) driver()).executeScript("arguments[0].click();", el);
    }

    private static void sleep(long ms) {
        try { Thread.sleep(ms); } catch (InterruptedException ignored) {}
    }
}