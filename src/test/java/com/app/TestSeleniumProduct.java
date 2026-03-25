package com.app;


import static org.junit.Assert.assertTrue;
import static org.junit.jupiter.api.Assertions.*;

import java.time.Duration;

import org.junit.jupiter.api.Test;
import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

class TestSeleniumProduct {
	
	WebDriver driver;
	
	@Test
	public void Pageloads() {
		driver=new ChromeDriver();
		driver.get("http://localhost:5173/");
		driver.quit();
	}
	


	@Test 
	public void searchButton() {
		driver =new ChromeDriver();
		driver.get("http://localhost:5173/");
		WebElement btn=driver.findElement(By.id("btn"));	 
		assertTrue(btn.isEnabled());
		driver.quit();
	}
	
	@Test
	public void BlankSearch() {
		
		driver =new ChromeDriver();
		driver.get("http://localhost:5173/");
		WebElement btn=driver.findElement(By.id("btn"));
		btn.click();
		WebElement message =driver.findElement(By.xpath("//*[contains(text(),'Please type')]"));
	    assertTrue(message.isDisplayed());
		driver.quit();
		
	}
	
	@Test
	public void typeInSearchBar() {
		
		driver =new ChromeDriver();
		driver.get("http://localhost:5173/");
		WebElement type=driver.findElement(By.id("Search"));
		type.sendKeys("Ring");
		driver.quit();
	}
	
	@Test
	public void Search() {
		
		driver =new ChromeDriver();
		driver.get("http://localhost:5173/");
		driver.findElement(By.id("Search"))
		.sendKeys("Ring");
		WebElement btn=driver.findElement(By.id("btn"));
		btn.click();
		WebElement message = driver.findElement(By.xpath("//*[contains(text(),'Please type any product name in the selected category')]"));
		assertTrue(message.isDisplayed());
		driver.quit();
		
	}
	
	@Test
	public void categoryDropDown() {
		driver =new ChromeDriver();
		driver.get("http://localhost:5173/");
		WebElement dropdown=driver.findElement(By.xpath("//select"));
		dropdown.sendKeys("Accessories");
		driver.quit();
		
	}
	
	@Test
	public void selectCategory() {
		
		driver =new ChromeDriver();
		driver.get("http://localhost:5173/");
		WebElement dropdown=driver.findElement(By.xpath("//select"));
		dropdown.sendKeys("Accessories");
		WebElement btn=driver.findElement(By.id("btn"));
		btn.click();
		WebElement message =driver.findElement(By.xpath("//*[contains(text(),'Please type')]"));
	    assertTrue(message.isDisplayed());
		driver.quit();
		
	}
	
	@Test 
	public void searchWithCategory() {
		driver =new ChromeDriver();
		driver.get("http://localhost:5173/");
		driver.findElement(By.id("Search"))
		.sendKeys("Ring");
		 
		driver.findElement(By.xpath("//select"))
		.sendKeys("Accessories");
		 
		driver.findElement(By.id("btn"))
		.click();
		 
		WebElement table = driver.findElement(By.xpath("//table"));
		 
		assertTrue(table.isDisplayed());
		
		driver.quit();
	}
	
	@Test 
	public void searchWithOutCategory() {
		driver =new ChromeDriver();
		driver.get("http://localhost:5173/");
		driver.findElement(By.id("Search")).sendKeys("Ring");
		driver.findElement(By.id("btn")).click();
		WebElement message = driver.findElement(By.xpath("//*[contains(text(),'Please type any product name in the selected category')]"));
		assertTrue(message.isDisplayed());
		driver.quit();
	}
	
	@Test
	void wrongProduct(){
	 
	WebDriver driver = new ChromeDriver();
	driver.get("http://localhost:5173");
	driver.findElement(By.id("Search")).sendKeys("XYZProduct");
	 
	driver.findElement(By.xpath("//select")).sendKeys("Accessories");
	 
	driver.findElement(By.id("btn")).click();
	 
	try{
	Thread.sleep(2000);
	}catch(Exception e){}
	int rows = driver.findElements(By.xpath("//tbody/tr")).size();
	assertTrue(rows == 0);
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
	WebElement addButton = wait.until(
	ExpectedConditions.elementToBeClickable(
	By.xpath("//button[contains(text(),'Add to Cart')]")
	));
	 
	addButton.click();

	Alert alert = wait.until(ExpectedConditions.alertIsPresent());
	 
	String alertText = alert.getText();
	assertTrue(alertText.contains("Added"));
	 
	alert.accept();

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

}
