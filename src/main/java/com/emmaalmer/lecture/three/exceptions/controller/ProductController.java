package com.emmaalmer.lecture.three.exceptions.controller;

import com.emmaalmer.lecture.three.exceptions.Product;
import com.emmaalmer.lecture.three.exceptions.service.ProductService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import jakarta.validation.Valid;


@RestController
public class ProductController {

    ProductService productService;

    public ProductController(ProductService productService) {
        this.productService = productService;
    }

    @PostMapping
    public ResponseEntity postProduct(@RequestBody @Valid Product product){

        Product p = productService.createProduct(product);

        if (p == null){
            return ResponseEntity.status(404).build();
        }
        return ResponseEntity.ok(p);
    }

    @GetMapping
    public ResponseEntity getProduct(@RequestParam String name){

        Product p = productService.findByName(name);

        if (p == null){
            return ResponseEntity.status(404).build();
        }
        return ResponseEntity.ok(p);

    }
}
