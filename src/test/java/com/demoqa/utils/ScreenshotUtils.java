package com.demoqa.utils;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

import java.io.File;
import java.nio.file.Path;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public final class ScreenshotUtils {
    private static final DateTimeFormatter TS = DateTimeFormatter.ofPattern("yyyyMMdd-HHmmssSSS");

    private ScreenshotUtils() {
    }

    public static Path savePng(WebDriver driver, String name) {
        try {
            File src = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
            String safeName = (name == null ? "scenario" : name)
                    .replaceAll("[^a-zA-Z0-9-_\\.]", "_");
            Path out = Path.of("target", "screenshots", safeName + "-" + TS.format(LocalDateTime.now()) + ".png");
            FileUtils.forceMkdirParent(out.toFile());
            FileUtils.copyFile(src, out.toFile());
            return out;
        } catch (Exception e) {
            throw new RuntimeException("Failed to capture screenshot", e);
        }
    }
}


