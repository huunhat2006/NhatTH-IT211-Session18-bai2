package com.restaurant.session18bai2.service;

import com.restaurant.session18bai2.entity.Product;

import java.util.List;

public interface ProductService {

    List<Product> findAll();

    Product save(Product product);

    Product update(Long id, Product product);

    void delete(Long id);
}