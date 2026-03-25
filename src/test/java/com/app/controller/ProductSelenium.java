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
	void addToCart(){
	 
	WebDriver driver = new ChromeDriver();
	WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
	 
	driver.get("http://localhost:5173");
	 
	driver.findElement(By.xpath("//input[@placeholder='Search product']"))
	.sendKeys("Ring");
	 
	driver.findElement(By.xpath("//select")).sendKeys("Accessories");
	 
	driver.findElement(By.xpath("//button[text()='Search']")).click();
	 
	// wait for Add to Cart button to appear
	WebElement addButton = wait.until(
	ExpectedConditions.elementToBeClickable(
	By.xpath("//button[contains(text(),'Add to Cart')]")
	));
	 
	addButton.click();
	 
	// wait for alert
	Alert alert = wait.until(ExpectedConditions.alertIsPresent());
	 
	String alertText = alert.getText();
	assertTrue(alertText.contains("Added"));
	 
	alert.accept();
	 
	// wait for cart page
	wait.until(ExpectedConditions.urlContains("cart"));
	 
	assertTrue(driver.getCurrentUrl().contains("cart"));
	 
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
	
