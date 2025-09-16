package com.example.demo.Dto;

import lombok.Data;

@Data
public class ProductDto {
    private long Product_ID;
    private String Product_Name;
    private String Category;
    private String Supplier;
    private String Price;
    private String Cost;
    private String Tax;
    private String Quantity;
}
