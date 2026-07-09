package com.codewithsky.store.PMS;

import org.springframework.stereotype.Service;

@Service
public class ProductService {

    private final ProductRepository productRepository;
    private final DiscountService discountService;

    public ProductService(ProductRepository productRepository, DiscountService discountService) {
        this.productRepository = productRepository;
        this.discountService = discountService;
    }

    public void addProduct(Product product) {
        System.out.println("Product marked price is: " + product.getPrice());

        if(productRepository.findById(product.getId()) != null) {
            throw new IllegalArgumentException(product.getName()+" is already exist in product list.");
        }
        productRepository.save(product);
        calculateFinalPrice(product);
    }

    public void calculateFinalPrice(Product product) {
        int discount = discountService.calculateDiscount(product.getPrice());
        double finalPrice = product.getPrice() * (1 - (double) discount / 100);
        System.out.println("Product final price is: " + finalPrice);
    }

}
