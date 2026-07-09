package com.codewithsky.store.PMS;

public interface ProductRepository {
    void save(Product product);
    Product findById(Long id);
}
