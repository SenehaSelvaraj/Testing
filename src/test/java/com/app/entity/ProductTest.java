package com.app.entity;
 
import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
 
public class ProductTest {
	
	Product product;
	
	@BeforeEach()
	void setup() {
		
		product=new Product();
		 
		product.setId(1);
		product.setName("Laptop");
		product.setCategory("Electronics");
		product.setPrice(50000);
		product.setStock(10);
		product.setRatings(4);
		
		
	}
 
	@Test
	void testProductFields(){
	 
	assertEquals(1,product.getId());
	assertEquals("Laptop",product.getName());
	assertEquals("Electronics",product.getCategory());
	assertEquals(50000,product.getPrice());
	assertEquals(10,product.getStock());
	assertEquals(4,product.getRatings());
	 
	}
	 
	@Test
	void testNotEquals(){
	 
	assertNotEquals("Phone",product.getName());
	 
	}
	 

 
}
 