package com.example.demo.Service;

import com.example.demo.Dto.ProductDto;
import com.example.demo.Entity.ProductEntity;
import com.example.demo.Repository.ProductRepository;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@Transactional
public class ProductServiceImpl implements ProductService {

    @Autowired
    private ProductRepository productRepository;


    @Override
    public ProductEntity createProduct(ProductDto productDto) {
        ProductEntity productEntity = new ProductEntity();
        productEntity.setProduct_ID(productDto.getProduct_ID());
        productEntity.setProduct_Name(productDto.getProduct_Name());
        productEntity.setCategory(productDto.getCategory());
        productEntity.setSupplier(productDto.getSupplier());
        productEntity.setPrice(productDto.getPrice());
        productEntity.setCost(productDto.getCost());
        productEntity.setTax(productDto.getTax());
        productEntity.setQuantity(productDto.getQuantity());
        return productRepository.save(productEntity);

    }

    @Override
    public ProductEntity getAllProducts(ProductDto productDto) {
        ProductEntity ProductEntity = new ProductEntity();
        return (ProductEntity) List.of(ProductEntity);



    }

    @Override
    public ProductEntity updateProduct(ProductDto productDto) {
        ProductEntity productEntity = new ProductEntity();
        productEntity.setProduct_ID(productDto.getProduct_ID());
        productEntity.setProduct_Name(productDto.getProduct_Name());
        productEntity.setCategory(productDto.getCategory());
        productEntity.setSupplier(productDto.getSupplier());
        productEntity.setPrice(productDto.getPrice());
        productEntity.setCost(productDto.getCost());
        productEntity.setTax(productDto.getTax());
        productEntity.setQuantity(productDto.getQuantity());
        return productRepository.save(productEntity);

    }

    @Override
    public void deleteProduct(Long id) {
        productRepository.deleteById(id);

    }
}
