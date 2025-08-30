package com.gherrada22.saucelabs;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class ShoppingCartTest extends BaseTest {

    @Test
    public void testAddBackpackToCart() {
        ProductPage productPage = new ProductPage(driver);
        productPage.addProductToCart("Sauce Labs Backpack");
        productPage.goToCart();

        By productInCart = By.xpath("//android.widget.TextView[@text='Sauce Labs Backpack']");
        Assertions.assertTrue(driver.findElement(productInCart).isDisplayed(),
            "El producto 'Sauce Labs Backpack' no fue encontrado en el carrito.");
    }

    @Test
    public void testAddTshirtToCart() {
        ProductPage productPage = new ProductPage(driver);
        productPage.addProductToCart("Sauce Labs Bolt T-Shirt");
        productPage.goToCart();

        By productInCart = By.xpath("//android.widget.TextView[@text='Sauce Labs Bolt T-Shirt']");
        Assertions.assertTrue(driver.findElement(productInCart).isDisplayed(),
            "El producto 'Sauce Labs Bolt T-Shirt' no fue encontrado en el carrito.");
    }

    @Test
    public void testAddTwoBikeLightsToCart() {
        ProductPage productPage = new ProductPage(driver);
        productPage.addProductToCart("Sauce Labs Bike Light");
        productPage.addProductToCart("Sauce Labs Bike Light");
        productPage.goToCart();

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
        By productTitle = By.xpath("//android.widget.TextView[@text='Sauce Labs Bike Light']");
        wait.until(ExpectedConditions.visibilityOfElementLocated(productTitle));

        // ESTA ES LA LÍNEA CORREGIDA. Usa un XPath robusto en lugar de AppiumBy
        By productCounter = By.xpath("//android.widget.TextView[@text='Sauce Labs Bike Light']/following-sibling::android.view.ViewGroup//android.widget.TextView[@content-desc='counter amount']");

        WebElement counter = driver.findElement(productCounter);
        Assertions.assertEquals("2", counter.getText(), "La cantidad del producto no es 2.");
    }
}
