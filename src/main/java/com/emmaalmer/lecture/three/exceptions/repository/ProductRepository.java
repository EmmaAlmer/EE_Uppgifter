package com.emmaalmer.lecture.three.exceptions.repository;

import com.emmaalmer.lecture.three.exceptions.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface ProductRepository extends JpaRepository<Product, Long> {

    public Optional<Product> findByName(String name);
}
