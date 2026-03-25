package com.app.controller;
 
import java.util.List;
 
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
 
import com.app.entity.Product;
import com.app.repo.ProductRepo;
 
@RestController
@RequestMapping("/products")
@CrossOrigin(origins="http://localhost:5173/")
 
public class ProductController {
 
private final ProductRepo repo;
 
public ProductController(ProductRepo repo){
this.repo=repo;
}
 
@GetMapping
public ResponseEntity<?> searchProducts(
@RequestParam(required=false) String category,
@RequestParam(required=false) String name){
 
if(name==null || name.isBlank()){
return ResponseEntity.badRequest().body("Please type anything to search");
}
 
if(category==null || category.isBlank()){
return ResponseEntity.badRequest().body("Please type any product name in the selected category");
}
 
List<Product> list = repo.findByCategoryIgnoreCaseAndNameContainingIgnoreCase(category,name);
 
if(list.isEmpty()){
return ResponseEntity.ok("No items available to the "+name);
}
 
return ResponseEntity.ok(list);
 
}
}
 