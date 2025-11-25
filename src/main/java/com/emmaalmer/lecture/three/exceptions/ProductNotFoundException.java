package com.emmaalmer.lecture.three.exceptions;

public class ProductNotFoundException extends RuntimeException {

    public ProductNotFoundException(String name){

        super("error: product not found");
    }
}
