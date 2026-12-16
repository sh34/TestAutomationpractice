package DriverManeger;

import Config.ConfigManager;

import org.openqa.selenium.WebDriver;

public final class WebDriverManeger {

    private WebDriverManeger() {
    }

    private static final ThreadLocal<WebDriver> driverThreadLocal =
            new ThreadLocal<>();

    public static void setDriver(WebDriver driver) {
        driverThreadLocal.set(driver);
    }
    
    public static WebDriver getDriver() {
        return driverThreadLocal.get();
    }

    public static void quitDriver() {

        WebDriver driver = driverThreadLocal.get();

        if (driver != null) {

            driver.quit();

            driverThreadLocal.remove();
        }
    }
}