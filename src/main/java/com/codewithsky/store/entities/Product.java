package com.codewithsky.store.entities;

import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;
import java.util.HashSet;
import java.util.Set;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "HB_PRODUCTS")
public class Product {

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "product_seq")
    @SequenceGenerator(
            name = "product_seq",
            sequenceName = "HB_PRODUCTS_SEQ",
            allocationSize = 1
    )
    @Column(name = "ID")
    private Integer ID;

    @Column(name = "NAME")
    private String NAME;

    @Column(name = "PRICE")
    private BigDecimal PRICE;

    @ManyToOne(cascade = CascadeType.PERSIST)
    @JoinColumn(name = "CATEGORY_ID")
    private Category category;

    @ManyToMany
    private Set<User> users = new HashSet<>();

}
