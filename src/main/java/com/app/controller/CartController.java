package com.app.controller;
 
import java.util.Map;
 
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
 
import com.app.entity.Product;
import com.app.repo.ProductRepo;
import com.app.service.CartService;
 
@RestController
@RequestMapping("/cart")
@CrossOrigin(origins="http://localhost:5173/")
 
public class CartController {
 
private final CartService cartService;
private final ProductRepo repo;
public CartController(CartService cartService,ProductRepo repo){
this.cartService=cartService;
this.repo=repo;
}
 
@PostMapping
public ResponseEntity<?> addToCart(@RequestParam int id){
 
Product product = repo.findById(id).orElse(null);
 
if(product==null){
return ResponseEntity.notFound().build();
}
 
if(product.getStock()<=0){
return ResponseEntity.badRequest().body("No stock available");
}
 
cartService.addProduct(product);
 
return ResponseEntity.ok("Added to cart");
}
 
@DeleteMapping
public ResponseEntity<?> remove(@RequestParam int id){
 
cartService.removeProduct(id);
 
return ResponseEntity.ok("Removed from cart");
}
 
@GetMapping
public ResponseEntity<?> viewCart(){
 
return ResponseEntity.ok(Map.of(
"items",cartService.getCartItems(),
"totalPrice",cartService.getTotalPrice(),
"totalCount",cartService.getCartItems().size()
));
 
}
 
}
