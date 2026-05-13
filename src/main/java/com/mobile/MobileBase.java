package com.mobile;

import io.appium.java_client.functions.ExpectedCondition;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;
import org.openqa.selenium.By;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.StaleElementReferenceException;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

/**
 * @author Karla Ccallo
 */
public class MobileBase {
    public MobileBase() {
        PageFactory.initElements(MobileDriverManager.getDriver(), this);
    }

    // ✅ CAMBIO: WebElement en lugar de MobileElement
    public WebElement waitUntilVisibilityElement(int timeOnSeconds, WebElement element) {
        WebDriverWait wait =
                new WebDriverWait(MobileDriverManager.getDriver(), timeOnSeconds);

        return wait.until(ExpectedConditions.visibilityOf(element));
    }

    public boolean isObjectVisibleBySeconds(WebElement element) {
        try {
            return element.isDisplayed();
        } catch (NoSuchElementException | StaleElementReferenceException e) {
            System.out.println("Error: " + e);
            return false;
        }
    }

    public WebElement getMobileElementByXPath(String xPath) {
        return MobileDriverManager.getDriver().findElement(By.xpath(xPath));
    }

    public void clickElement(WebElement element) {
        element.click();
    }

    public void sendKey(WebElement element, String input) {
        element.sendKeys(input);
    }

    public String getText(WebElement element) {
        return element.getText();
    }

    public void explicitWaiting(int seconds, ExpectedCondition<?> expectedCondition) {

        new WebDriverWait(MobileDriverManager.getDriver(), seconds)
                .until(ExpectedConditions.refreshed(expectedCondition));
    }
}
