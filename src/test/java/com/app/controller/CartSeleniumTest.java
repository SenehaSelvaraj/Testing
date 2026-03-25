package com.app.controller;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class CartSeleniumTest {
	 
	@Test
	void addToCart(){
	 
	WebDriver driver = new ChromeDriver();
	driver.get("http://localhost:5173");
	 
	driver.findElement(By.id("category")).sendKeys("Electronics");
	driver.findElement(By.id("search")).sendKeys("Laptop");
	driver.findElement(By.id("searchBtn")).click();
	 
	driver.findElement(By.id("addCart1")).click();
	 
	WebElement message = driver.findElement(By.id("successMsg"));
	 
	assertTrue(message.getText().contains("Added"));
	 
	driver.quit();
	 
	}
	 
	@Test
	void removeFromCart(){
	 
	WebDriver driver = new ChromeDriver();
	driver.get("http://localhost:5173");
	 
	driver.findElement(By.id("cartBtn")).click();
	 
	driver.findElement(By.id("remove1")).click();
	 
	WebElement msg = driver.findElement(By.id("removeMsg"));
	 
	assertTrue(msg.isDisplayed());
	 
	driver.quit();
	 
	}
	 
	@Test
	void viewCart(){
	 
	WebDriver driver = new ChromeDriver();
	driver.get("http://localhost:5173");
	 
	driver.findElement(By.id("cartBtn")).click();
	 
	WebElement cart = driver.findElement(By.id("cartItems"));
	 
	assertTrue(cart.isDisplayed());
	 
	driver.quit();
	 
	}
	 
	}
	 
