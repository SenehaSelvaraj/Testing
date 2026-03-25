package com.app.service;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import com.app.entity.Product;

class ServiceTest {

		CartService service;
		Product product;
		
		@BeforeEach()
		void setup() {
			service=new CartService();
			product=new Product();
			
			product.setId(1);
			product.setName("Ring");
			product.setCategory("Accessories");
			product.setPrice(1000);
			product.setStock(4);
			product.setRatings(4);
		}
		
		@Test
		void addProduct() {
		 
		service.addProduct(product);
		 
		assertEquals(1,service.getCartItems().size());
		 
		}
		 
		@Test
		void removeProduct() {
		 
		service.addProduct(product);
		service.removeProduct(1);
		 
		assertEquals(0,service.getCartItems().size());
		 
		}
		 
		@Test
		void priceCheck() {
		 
		service.addProduct(product);
		 
		assertEquals(1000,service.getTotalPrice());
		 
		}
		 
		@Test
		void emptyCartPrice(){
		 
		assertEquals(0,service.getTotalPrice());
		 
		}
		 
	}
