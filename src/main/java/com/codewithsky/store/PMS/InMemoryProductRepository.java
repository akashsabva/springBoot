package com.codewithsky.store.PMS;

import com.codewithsky.store.User;
import org.springframework.stereotype.Repository;

import java.util.HashMap;
import java.util.Map;

@Repository
public class InMemoryProductRepository implements ProductRepository {

    private final Map<Long, Product> products = new HashMap<>();

    @Override
    public void save(Product product) {
        products.put(product.getId(), product);
        System.out.println("PRODUCT HAS BEEN SAVED" + products);
    }

    @Override
    public Product findById(Long id) {
        return products.getOrDefault(id, null);
    }

}
