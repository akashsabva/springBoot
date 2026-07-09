package com.codewithsky.store.dtos;

import lombok.Data;

import java.math.BigDecimal;

@Data
public class ProductDto {
    private Integer ID;
    private String NAME;
    private BigDecimal PRICE;
    private Integer categoryId;
}
