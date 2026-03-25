package com.app.controller;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.time.Duration;

import org.junit.jupiter.api.Test;
import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

class ProductSelenium {
	 
	@Test
	void searchProduct(){
	 
	WebDriver driver = new ChromeDriver();
	 
	driver.get("http://localhost:5173");
	 
	driver.findElement(By.xpath("//input[@placeholder='Search product']"))
	.sendKeys("Ring");
	 
	driver.findElement(By.xpath("//select"))
	.sendKeys("Accessories");
	 
	driver.findElement(By.xpath("//button[text()='Search']"))
	.click();
	 
	WebElement table = driver.findElement(By.xpath("//table"));
	 
	assertTrue(table.isDisplayed());
	
	driver.quit();
	 
	}
	
	@Test
	void emptySearch(){
	 
	WebDriver driver = new ChromeDriver();
	 
	driver.get("http://localhost:5173");
	 
	driver.findElement(By.xpath("//button[text()='Search']")).click();
	 
	WebElement message =
	driver.findElement(By.xpath("//*[contains(text(),'Please type')]"));
	 
	assertTrue(message.isDisplayed());
	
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
	void removeProduct(){
	 
	WebDriver driver = new ChromeDriver();
	 
	driver.get("http://localhost:5173/cart");
	 
	driver.findElement(By.xpath("//button[contains(text(),'Remove')]"))
	.click();
	 
	driver.quit();
	 
	}
	 
	@Test
	void productWithoutCategory(){
	 
	WebDriver driver = new ChromeDriver();
	 
	driver.get("http://localhost:5173");
	 
	driver.findElement(By.xpath("//input[@placeholder='Search product']"))
	.sendKeys("Ring");
	 
	driver.findElement(By.xpath("//button[text()='Search']")).click();
	 
	WebElement message = driver.findElement(
	By.xpath("//*[contains(text(),'Please type any product name in the selected category')]")
	);
	 
	assertTrue(message.isDisplayed());
	 
	driver.quit();
	}
	 
	
	@Test
	void wrongProduct(){
	 
	WebDriver driver = new ChromeDriver();
	 
	driver.get("http://localhost:5173");
	 
	driver.findElement(By.xpath("//input[@placeholder='Search product']"))
	.sendKeys("XYZProduct");
	 
	driver.findElement(By.xpath("//select"))
	.sendKeys("Accessories");
	 
	driver.findElement(By.xpath("//button[text()='Search']")).click();
	 
	try{
	Thread.sleep(2000);
	}catch(Exception e){}
	 
	// check table rows
	int rows = driver.findElements(By.xpath("//tbody/tr")).size();
	 
	assertTrue(rows == 0);
	 
	driver.quit();
	}
	 
	
	
	 
	 
	 
}
	
