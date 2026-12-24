package com.example.Spring_Testing.controller;

import com.example.Spring_Testing.entity.Product;
import com.example.Spring_Testing.ProductService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/products")
public class ProductController {


    private ProductService productService;
    public ProductController(ProductService productService){
        this.productService=productService;
    }

    @PostMapping
    public ResponseEntity<Product> CreateProduct(@RequestBody Product product){

        return ResponseEntity.ok(productService.saveProduct(product));
    }

    @GetMapping("/{id}")
    public Product GetProduct(@PathVariable long id){
        return productService.FindById(id);
    }
}
