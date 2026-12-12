
package com.ecommerce.automation.tests.mobile;

import org.testng.annotations.Test;

import com.ecommerce.automation.mobile.MobileDriverManager;

public class AppiumConnectionTest {

    @Test
    public void verifyAppiumConnection() {

        try {
            MobileDriverManager.startDriver();

            String deviceName = MobileDriverManager
                    .getDriver()
                    .getCapabilities()
                    .getCapability("deviceName")
                    .toString();

            System.out.println("Device connected: " + deviceName);

        } finally {
            MobileDriverManager.quitDriver();
        }
    }
}
