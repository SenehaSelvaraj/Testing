package com.app.controller;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

import java.util.Optional;

import org.junit.jupiter.api.Test;
import org.springframework.http.ResponseEntity;

import com.app.entity.Product;
import com.app.repo.ProductRepo;
import com.app.service.CartService;

public class CartControllerTest {
 
@Test
void addToCart_success() {
 
CartService service = mock(CartService.class);
ProductRepo repo = mock(ProductRepo.class);
 
Product product = new Product();
product.setId(1);
product.setStock(5);
 
when(repo.findById(1)).thenReturn(Optional.of(product));
 
CartController controller = new CartController(service, repo);
 
ResponseEntity<?> response = controller.addToCart(1);
 
assertEquals(200, response.getStatusCode().value());
}
 
@Test
void addToCart_productNotFound() {
 
CartService service = mock(CartService.class);
ProductRepo repo = mock(ProductRepo.class);
 
when(repo.findById(1)).thenReturn(Optional.empty());
 
CartController controller = new CartController(service, repo);
 
ResponseEntity<?> response = controller.addToCart(1);
 
assertEquals(404, response.getStatusCode().value());
}
 
@Test
void addToCart_noStock() {
 
CartService service = mock(CartService.class);
ProductRepo repo = mock(ProductRepo.class);
 
Product product = new Product();
product.setId(1);
product.setStock(0);
 
when(repo.findById(1)).thenReturn(Optional.of(product));
 
CartController controller = new CartController(service, repo);
 
ResponseEntity<?> response = controller.addToCart(1);
 
assertEquals(400, response.getStatusCode().value());
}
 
@Test
void removeFromCart() {
 
CartService service = mock(CartService.class);
ProductRepo repo = mock(ProductRepo.class);
 
CartController controller = new CartController(service, repo);
 
ResponseEntity<?> response = controller.remove(1);
 
assertEquals(200, response.getStatusCode().value());
}
 
}
 