package com.app.service;
 
import java.util.*;
 
import org.springframework.stereotype.Service;
 
import com.app.entity.Product;
 
@Service
public class CartService {
 
private final Map<Integer,Product> cart = new HashMap<>();
 
public void addProduct(Product product){
 
if(product.getStock()<=0){
throw new RuntimeException("No stock available");
}
 
cart.put(product.getId(),product);
}
 
public void removeProduct(int id){
cart.remove(id);
}
 
public List<Product> getCartItems(){
return new ArrayList<>(cart.values());
}
 
public double getTotalPrice(){
return cart.values()
.stream()
.mapToDouble(Product::getPrice)
.sum();
}
 
}
 