package com.example.demo.Controller;

import com.example.demo.Dto.ProductDto;
import com.example.demo.Entity.ProductEntity;
import com.example.demo.Entity.UserEntity;
import com.example.demo.Service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import com.example.demo.StandardResponse.StandardResponse;
import org.springframework.http.ResponseEntity;

@RestController
@CrossOrigin("*")
@RequestMapping("/api/products")
public class ProductController {
    @Autowired
    private  ProductService ProductService;

    @PostMapping("/Create")
    public ResponseEntity<StandardResponse> createProduct(@RequestBody ProductDto productDto) {
        try {
            ProductEntity CreatedProduct = ProductService.createProduct(productDto);
            return ResponseEntity.ok(
                    new StandardResponse("success", "Product created successfully", CreatedProduct, 2000)
            );
        } catch (Exception e) {
            return ResponseEntity.ok(
                    new StandardResponse("Error", "Product Creation Failed", null, 4000)
            );
        }

    }

    @GetMapping("/Get_All_Products")
    public StandardResponse GetAllProducts(@RequestBody ProductDto productDto) {
        try{
            ProductEntity GetAllProducts = ProductService.getAllProducts(productDto);
            return new StandardResponse("success", "Products retrieved successfully", GetAllProducts, 2000);
        }
        catch(Exception e) {
            return ResponseEntity.ok(
             new StandardResponse("Error", "Products retrieval Failed", null, 4000)).getBody();
        }
    }

    @PutMapping("/Update_Product/{id}")
    public StandardResponse updateProduct(@PathVariable Long id, @RequestBody ProductDto productDto) {
       try{
           ProductEntity UpdatedProduct = ProductService.updateProduct(productDto);
           return ResponseEntity.ok(
           new StandardResponse("success", "Product updated successfully", UpdatedProduct, 2000)).getBody();
       }
       catch(Exception e){
           return ResponseEntity.ok(
           new StandardResponse("Error", "Product Update Failed", null, 4000)).getBody();
       }
    }

    @DeleteMapping("/Delete_Product/{id}")
    public StandardResponse deleteProduct(@PathVariable Long id) {
        try{
            ProductService.deleteProduct(id);
            return ResponseEntity.ok(
            new StandardResponse("success", "Product deleted successfully", null, 2000)).getBody();
        }
        catch(Exception e){
            return ResponseEntity.ok(
             new StandardResponse("Error", "Product Deletion Failed", null, 4000)).getBody();
        }
    }


}
