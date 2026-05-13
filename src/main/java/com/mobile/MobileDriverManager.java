package com.mobile;

import io.appium.java_client.AppiumDriver;
import io.appium.java_client.MobileElement;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.ios.IOSDriver;
import lombok.Getter;
import org.openqa.selenium.remote.DesiredCapabilities;

import java.net.MalformedURLException;
import java.net.URL;
import java.util.Locale;
import java.util.concurrent.TimeUnit;
import java.util.logging.Level;
import java.util.logging.Logger;

public class MobileDriverManager {
    private static AppiumDriver<MobileElement> driver;

    public static AppiumDriver<MobileElement> getDriver() {
        return driver;
    }


    public static void setDriver(AppiumDriver<MobileElement> driver) {
        MobileDriverManager.driver = driver;
    }

   // public static DesiredCapabilities desiredCapabilities = new DesiredCapabilities();

    public static String appiumHub = "http://127.0.0.1:4723";

    public static void setMobileDriver() {
        DesiredCapabilities desiredCapabilities = new DesiredCapabilities();
        desiredCapabilities.setCapability("platformName", "Android");
        desiredCapabilities.setCapability("platformVersion", "14");
        desiredCapabilities.setCapability("automationName", "UIAutomator2");
        desiredCapabilities.setCapability("deviceName", "Pixel 10");
        desiredCapabilities.setCapability("udid", "emulator-5554");
        desiredCapabilities.setCapability("noReset", false);
      desiredCapabilities.setCapability("app","C:/Users/User/Downloads/evaluacion-mobile-appium/src/test/resources/app/mda-2.0.2-23.apk");

        try {

            driver = new AppiumDriver<>(
                    new URL(appiumHub),
                    desiredCapabilities
            );

            driver.manage()
                    .timeouts()
                    .implicitlyWait(60, TimeUnit.SECONDS);

            setDriver(driver);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void quitDriver() {

       if (driver != null) {
           driver.quit();
            driver = null;
        }
    }
}