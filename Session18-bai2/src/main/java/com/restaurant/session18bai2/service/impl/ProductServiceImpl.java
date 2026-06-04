package com.restaurant.session18bai2.service.impl;

import com.restaurant.session18bai2.entity.Product;
import com.restaurant.session18bai2.repository.ProductRepository;
import com.restaurant.session18bai2.service.ProductService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ProductServiceImpl implements ProductService {

    private final ProductRepository repository;

    @Override
    public List<Product> findAll() {
        return repository.findAll();
    }

    @Override
    public Product save(Product product) {
        return repository.save(product);
    }

    @Override
    public Product update(Long id, Product product) {

        Product old = repository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("sp k tim thay"));

        old.setName(product.getName());
        old.setDescription(product.getDescription());
        old.setPrice(product.getPrice());
        old.setSize(product.getSize());
        old.setToppings(product.getToppings());

        return repository.save(old);
    }

    @Override
    public void delete(Long id) {
        repository.deleteById(id);
    }
}