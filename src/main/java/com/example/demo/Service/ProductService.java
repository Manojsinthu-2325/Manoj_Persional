package com.example.demo.Service;

import com.example.demo.Dto.ProductDto;
import com.example.demo.Entity.ProductEntity;
import org.springframework.stereotype.Service;


public interface ProductService {
    ProductEntity createProduct(ProductDto productDto);
    ProductEntity getAllProducts(ProductDto productDto);
    ProductEntity updateProduct(ProductDto productDto);
    void deleteProduct(Long id);
}