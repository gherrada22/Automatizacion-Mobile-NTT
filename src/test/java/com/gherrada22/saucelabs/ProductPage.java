package com.gherrada22.saucelabs;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class ProductPage {
    private final AndroidDriver driver;
    private final WebDriverWait wait;
    
    private final By cartButton = AppiumBy.accessibilityId("cart badge");

    public ProductPage(AndroidDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    public void addProductToCart(String productName) {
        String uiSelector = "new UiScrollable(new UiSelector().scrollable(true))" +
                ".scrollIntoView(new UiSelector().text(\"" + productName + "\"))";
        driver.findElement(AppiumBy.androidUIAutomator(uiSelector));

        By addToCartButton = By.xpath(
            String.format("//android.widget.TextView[@text='%s']/..//android.widget.TextView[@text='Add To Cart']", productName)
        );
        
        wait.until(ExpectedConditions.elementToBeClickable(addToCartButton)).click();
    }

    public void goToCart() {
        wait.until(ExpectedConditions.elementToBeClickable(cartButton)).click();
    }
}
