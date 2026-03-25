package com.app.entity;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.junit.jupiter.api.*;

import static org.junit.jupiter.api.Assertions.*;

public class ProductUITest {

    WebDriver driver;

    @BeforeEach
    void setup() {
        driver = new ChromeDriver();
        driver.get("http://localhost:8080/products"); 
    }

    @Test
    void testProductDisplayedCorrectly() {
        WebElement id = driver.findElement(By.id("productId"));
        WebElement name = driver.findElement(By.id("productName"));
        WebElement category = driver.findElement(By.id("productCategory"));
        WebElement price = driver.findElement(By.id("productPrice"));
        WebElement stock = driver.findElement(By.id("productStock"));
        WebElement ratings = driver.findElement(By.id("productRatings"));

        assertEquals("1", id.getText());
        assertEquals("Laptop", name.getText());
        assertEquals("Electronics", category.getText());
        assertEquals("50000", price.getText());
        assertEquals("10", stock.getText());
        assertEquals("4", ratings.getText());
    }

    @AfterEach
    void tearDown() {
        driver.quit();
    }
}
