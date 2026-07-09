package com.codewithsky.store.repositories;

import com.codewithsky.store.entities.Category;
import com.codewithsky.store.entities.Product;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;

import java.math.BigDecimal;
import java.util.List;

public interface ProductRepository extends JpaRepository<Product, Integer> {

    List<Product> findProductByNAME(String name);

    List<Product> findFirst5ByNAMELikeOrderByPRICE(String name);

    List<Product> findByPRICEBetweenOrderByPRICE(BigDecimal min, BigDecimal max);

    @Modifying
    @Query("update Product p set p.PRICE = :newPrice where p.category.ID = :categoryId")
    void updatePriceByCategory(BigDecimal newPrice, Integer categoryId);

    List<Product> findProductByCategoryID(Integer categoryID);

    @EntityGraph(attributePaths = "category")
    @Query("select p from Product p")
    List<Product> findAllCategory();
}
