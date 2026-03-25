package com.app.controller;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

import java.util.List;

import org.junit.jupiter.api.Test;
import org.springframework.http.ResponseEntity;

import com.app.entity.Product;
import com.app.repo.ProductRepo;

public class ProductControllerTest {
 
@Test
void searchProducts_success() {
 
ProductRepo repo = mock(ProductRepo.class);
 
Product product = new Product();
product.setName("Laptop");
 
when(repo.findByCategoryIgnoreCaseAndNameContainingIgnoreCase("Electronics","Lap"))
.thenReturn(List.of(product));
 
ProductController controller = new ProductController(repo);
 
ResponseEntity<?> response = controller.searchProducts("Electronics","Lap");
 
assertEquals(200,response.getStatusCode().value());
}
 
@Test
void searchProducts_emptyName(){
 
ProductRepo repo = mock(ProductRepo.class);
ProductController controller = new ProductController(repo);
 
ResponseEntity<?> response = controller.searchProducts("Electronics","");
 
assertEquals(400,response.getStatusCode().value());
}
 
@Test
void searchProducts_emptyCategory(){
 
ProductRepo repo = mock(ProductRepo.class);
ProductController controller = new ProductController(repo);
 
ResponseEntity<?> response = controller.searchProducts("","Laptop");
 
assertEquals(400,response.getStatusCode().value());
}
 
@Test
void searchProducts_noResults(){
 
ProductRepo repo = mock(ProductRepo.class);
 
when(repo.findByCategoryIgnoreCaseAndNameContainingIgnoreCase("Electronics","Phone"))
.thenReturn(List.of());
 
ProductController controller = new ProductController(repo);
 
ResponseEntity<?> response = controller.searchProducts("Electronics","Phone");
 
assertEquals(200,response.getStatusCode().value());
}
 
}
 