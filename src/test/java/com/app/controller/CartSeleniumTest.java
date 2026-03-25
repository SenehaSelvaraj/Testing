package com.app.controller;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class CartSeleniumTest {

    @Test
    void search() {
        WebDriver driver = new ChromeDriver();
        driver.get("http://localhost:5173");

        driver.findElement(By.id("Search")).sendKeys("Pan");
        driver.findElement(By.name("Dropdown")).sendKeys("Kitchen items");
        driver.findElement(By.id("btn")).click();

        driver.quit();
    }

    @Test
    void viewCartTotals() {
        WebDriver driver = new ChromeDriver();
        driver.get("http://localhost:5173/cart");

        WebElement totalsCard = driver.findElement(By.className("card"));
        assertTrue(totalsCard.getText().contains("Total Items"));

        driver.quit();
    }

    @Test
    void addToCart() {
        WebDriver driver = new ChromeDriver();
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        driver.get("http://localhost:5173");

        // Search for product
        driver.findElement(By.id("Search")).sendKeys("Pan");
        driver.findElement(By.name("Dropdown")).sendKeys("Kitchen items");
        driver.findElement(By.id("btn")).click();

        // Click Add to Cart (updated id in frontend)
        WebElement addBtn = wait.until(
            ExpectedConditions.elementToBeClickable(By.id("Add to cart"))
        );
        addBtn.click();

        // Wait for navigation to cart page
        wait.until(ExpectedConditions.urlContains("/cart"));

        // Verify cart table is displayed
        WebElement cartTable = wait.until(
            ExpectedConditions.visibilityOfElementLocated(By.className("table"))
        );
        assertTrue(cartTable.isDisplayed());

        driver.quit();
    }

    @Test
    void removeFromCart() {
        WebDriver driver = new ChromeDriver();
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        driver.get("http://localhost:5173/cart");

        // Wait for remove button to be clickable
        WebElement removeBtn = wait.until(
            ExpectedConditions.elementToBeClickable(By.cssSelector(".btn.btn-danger"))
        );
        removeBtn.click();

        // Verify cart table still exists after removal
        WebElement cartTable = wait.until(
            ExpectedConditions.visibilityOfElementLocated(By.className("table"))
        );
        assertTrue(cartTable.isDisplayed());

        driver.quit();
    }
}
