package com.emmaalmer.lecture.three.exceptions.service;

import com.emmaalmer.lecture.three.exceptions.Product;
import com.emmaalmer.lecture.three.exceptions.ProductNotFoundException;
import com.emmaalmer.lecture.three.exceptions.repository.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class ProductService {

    ProductRepository productRepository;

    @Autowired
    public ProductService(ProductRepository productRepository){
        this.productRepository = productRepository;
    }

    public Product createProduct(Product product){

        return productRepository.save(product);
    }

    public Product findByName( String name) {
        return productRepository.findByName(name).orElseThrow(() -> new ProductNotFoundException(name));
    }
}

