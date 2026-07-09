package com.codewithsky.store.mappers;

import com.codewithsky.store.dtos.ProductDto;
import com.codewithsky.store.entities.Product;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface ProductMapper {
    @Mapping(target = "categoryId", source = "category.ID")
    ProductDto toDto(Product product);
}
