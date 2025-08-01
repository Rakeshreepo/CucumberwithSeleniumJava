package com.utils;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import io.github.bonigarcia.wdm.WebDriverManager;

public class DriverManager {
    
    private static ThreadLocal<WebDriver> driver = new ThreadLocal<>();

    // Initialize the WebDriver
    public static WebDriver getDriver() {
        if (driver.get() == null) {
            synchronized (DriverManager.class) {
                if (driver.get() == null) {
                    WebDriverManager.chromedriver().setup();
                    ChromeOptions options = new ChromeOptions();
                    options.addArguments("--remote-allow-origins=*");
                    options.addArguments("--start-maximized");
                    driver.set(new ChromeDriver(options));
                }
            }
        }
        return driver.get();
    }

    // Quit the WebDriver
    public static void quitDriver() {
        if (driver.get() != null) {
            driver.get().quit();
            driver.remove();
        }
    }
}
