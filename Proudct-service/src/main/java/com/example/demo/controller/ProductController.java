package com.example.demo.controller;


import com.example.demo.Entity.Product;
import com.example.demo.service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/products")
public class ProductController {

    @Autowired
    private ProductService productService;

    @PostMapping("/post")
    public Product createProduct(@RequestBody Product product){
        return productService.save(product);
    }

    @GetMapping
    public List<Product> getProducts(){
        return productService.getAll();
    }
}
