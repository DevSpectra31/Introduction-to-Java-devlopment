package com.example.Spring_Testing.service;


import com.example.Spring_Testing.ProductService;
import com.example.Spring_Testing.entity.Product;
import com.example.Spring_Testing.repository.ProductRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class ProductServiceTest {

    //-> created mock of productrepository not the actual
    @Mock
    private ProductRepository productRepository;

    @InjectMocks
    private ProductService productService;

    @Test
    void shouldreturnProductExists(){
        //arrange
        Product product = new Product(1L,"Laptop",50000,10);

        when(productRepository.findById(1L))
                .thenReturn(Optional.of(product));

        //act
        Product actualResult = productService.FindById(1L);

        //assert
        assertEquals(1L,actualResult.getId());
        assertEquals("Laptop",actualResult.getName());
        assertEquals(50000,actualResult.getPrice());
        assertEquals(10,actualResult.getStock());

        verify(productRepository).findById(1L);
    }
    @Test
    void shouldThrowExceptionProductNotFound() {

        when(productRepository.findById(99L))
                .thenReturn(Optional.empty());

        RuntimeException exception = assertThrows(
                RuntimeException.class,
                () -> productService.FindById(99L)
        );

        assertEquals("Product not found : 99",
                exception.getMessage());

        verify(productRepository).findById(99L);
    }
    @Test
    void shouldCreateProductWhenNameIsUnique() {
        // Arrange
        Product request =
                new Product(null, "Keyboard", 200, 5);

        Product savedProduct =
                new Product(10L, "Keyboard", 200, 5);

        when(productRepository.existsByName("Keyboard"))
                .thenReturn(false);

        when(productRepository.save(request))
                .thenReturn(savedProduct);

        // Act
        Product result =
                productService.saveProduct(request);

        // Assert
        assertEquals(10L, result.getId());
        assertEquals("Keyboard", result.getName());

        verify(productRepository)
                .existsByName("Keyboard");

        verify(productRepository)
                .save(request);
    }
    @Test
    void shouldRejectProductWhenNameAlreadyExists() {

        // Arrange
        Product request =
                new Product(null, "Keyboard", 200, 5);

        when(productRepository.existsByName("Keyboard"))
                .thenReturn(true);

        // Act and Assert
        assertThrows(
                IllegalArgumentException.class,
                () -> productService.saveProduct(request)
        );

        verify(productRepository)
                .existsByName("Keyboard");

        verify(productRepository, never())
                .save(any(Product.class));
    }
}