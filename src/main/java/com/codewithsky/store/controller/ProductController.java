package com.codewithsky.store.controller;

import com.codewithsky.store.dtos.ProductDto;
import com.codewithsky.store.dtos.UserDto;
import com.codewithsky.store.entities.Product;
import com.codewithsky.store.mappers.ProductMapper;
import com.codewithsky.store.repositories.ProductRepository;
import lombok.AllArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@AllArgsConstructor
@RestController
@RequestMapping("/products")
public class ProductController {

    private final ProductRepository productRepository;
    private final ProductMapper productMapper;

    @GetMapping
    public Iterable<ProductDto> getAllProducts(
            @RequestParam(required = false, name = "categoryId") Integer categoryId
    ) {
        List<Product> products;
        if (categoryId != null) {
            products = productRepository.findProductByCategoryID(categoryId);
        } else {
            products = productRepository.findAllCategory();
        }
        return products
                .stream()
                .map(productMapper::toDto)
                .toList();
    }

    @GetMapping("/{id}")
    public ResponseEntity<ProductDto> getProduct(@PathVariable  Integer id) {
        var product = productRepository.findById(id).orElse(null);
        if (product == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(productMapper.toDto(product));
    }
}
