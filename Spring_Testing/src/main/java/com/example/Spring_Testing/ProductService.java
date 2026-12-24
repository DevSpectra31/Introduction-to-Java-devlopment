package com.example.Spring_Testing;

import com.example.Spring_Testing.entity.Product;
import com.example.Spring_Testing.repository.ProductRepository;
import org.springframework.stereotype.Service;

@Service
public class ProductService {

    private ProductRepository productRepository;
    public ProductService(ProductRepository productRepository){
        this.productRepository=productRepository;
    }

    public Product saveProduct(Product product){
        boolean alreadyexists = productRepository.existsByName(product.getName());

        if (alreadyexists){
            throw new IllegalArgumentException("Product already exists");
        }

        return productRepository.save(product);
    }

    public Product FindById(Long id){

        return productRepository.findById(id).orElseThrow(()-> new RuntimeException("Product not found : " + id));
    }
}
