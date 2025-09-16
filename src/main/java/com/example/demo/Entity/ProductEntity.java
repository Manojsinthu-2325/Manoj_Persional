package com.example.demo.Entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import lombok.Data;

@Entity
@Data
public class ProductEntity {
    @Id
    @GeneratedValue(strategy = jakarta.persistence.GenerationType.IDENTITY)
    private long Product_ID;

    private String Product_Name;

    private String Category;

    private String Supplier;

    private String Price;

    private String Cost;

    private String Tax;

    private String Quantity;

}
