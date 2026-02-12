package utils;

import base.BaseClass;
import org.openqa.selenium.*;
import java.io.File;
import java.nio.file.Files;
import java.nio.file.Path;

public class ScreenShotUtil {

    public static byte[] getBytes() {
        return ((TakesScreenshot) BaseClass.getDriver()).getScreenshotAs(OutputType.BYTES);
    }

    public static String saveToFile(String namePrefix) {
        try {
            byte[] data = getBytes();
            String fileName = namePrefix + "_" + System.currentTimeMillis() + ".png";
            Path dir = Path.of("test-output", "screenshots");
            Files.createDirectories(dir);
            Path file = dir.resolve(fileName);
            Files.write(file, data);
            return file.toString();
        } catch (Exception e) {
            return "Screenshot failed: " + e.getMessage();
        }
    }
}