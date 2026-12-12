
package com.ecommerce.automation.mobile;

import java.net.MalformedURLException;
import java.net.URI;
import java.net.URL;
import java.time.Duration;

import org.openqa.selenium.WebDriverException;

import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;

public class MobileDriverManager {

    private static AndroidDriver driver;

    // Start Appium session and connect to Android emulator
    public static void startDriver() {

        try {

            UiAutomator2Options options = new UiAutomator2Options();

            options.setPlatformName("Android");
            options.setAutomationName("UiAutomator2");
            options.setDeviceName("Pixel_6");
            options.setUdid("emulator-5554");
            options.setPlatformVersion("16");

            // Launch Chrome browser for mobile web testing
            options.setCapability("browserName", "Chrome");

            options.setNoReset(true);
            options.setNewCommandTimeout(Duration.ofSeconds(120));

            URL appiumServerURL =
                    URI.create("http://127.0.0.1:4723").toURL();

            driver = new AndroidDriver(appiumServerURL, options);

            System.out.println("Appium session started successfully!");
            System.out.println("Connected device: Pixel 6");
            System.out.println("Browser: Chrome");

        } catch (MalformedURLException e) {

            throw new RuntimeException("Invalid Appium server URL", e);

        } catch (WebDriverException e) {

            throw new RuntimeException("Unable to start Appium session", e);
        }
    }

    // Get the current driver instance
    public static AndroidDriver getDriver() {

        if (driver == null) {
            throw new IllegalStateException(
                    "Driver is not initialized. Call startDriver() first.");
        }

        return driver;
    }

    // Close Appium session
    public static void quitDriver() {

        if (driver != null) {

            driver.quit();
            driver = null;

            System.out.println("Appium session closed.");
        }
    }
}
