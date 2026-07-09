package com.codewithsky.store.entities;

import jakarta.persistence.*;
import lombok.*;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "HB_CATEGORIES")
public class Category {

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "category_seq")
    @SequenceGenerator(
            name = "category_seq",
            sequenceName = "HB_CATEGORIES_SEQ",
            allocationSize = 1
    )
    @Column(name = "ID")
    private Integer ID;

    @Column(name = "NAME")
    private String NAME;

    @OneToMany(mappedBy = "category")
    private Set<Product> products = new HashSet<>();
}
