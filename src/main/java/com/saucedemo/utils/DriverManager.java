package com.saucedemo.utils;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class DriverManager {
    private static WebDriver driver;
    private static ConfigReader config = new ConfigReader();

    public static WebDriver getDriver() {
        if (driver == null) {
            String browser = config.getProperty("browser");
            boolean headless = Boolean.parseBoolean(config.getProperty("headless"));

            // Only support Chrome browser
            if (!"chrome".equalsIgnoreCase(browser)) {
                throw new RuntimeException("Only Chrome browser is supported. Requested: " + browser);
            }

            WebDriverManager.chromedriver().setup();
            ChromeOptions chromeOptions = new ChromeOptions();
            if (headless) {
                chromeOptions.addArguments("--headless");
            }
            driver = new ChromeDriver(chromeOptions);
        }
        return driver;
    }

    public static void quitDriver() {
        if (driver != null) {
            driver.quit();
            driver = null;
        }
    }
}