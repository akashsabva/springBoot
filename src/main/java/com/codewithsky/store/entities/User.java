package com.codewithsky.store.entities;

import jakarta.persistence.*;
import lombok.*;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

@Setter
@Getter
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name = "HB_USERS")
public class User {
    @Id
    @Column(name = "ID")
    private Integer ID;
    @Column(nullable = false, name = "NAME")
    private String NAME;
    @Column(nullable = false, name = "EMAIL")
    private String EMAIL;
    @Column(nullable = false, name = "PASSWORD")
    private String PASSWORD;

    @OneToMany(mappedBy = "user", cascade = {CascadeType.PERSIST, CascadeType.REMOVE}, orphanRemoval = true)
    @Builder.Default
    private List<Address> addresses = new ArrayList<>();

    public void addAddress(Address address) {
        addresses.add(address);
        address.setUser(this);
    }

    public void removeAddress(Address address) {
        addresses.remove(address);
        address.setUser(null);
    }

    public void addTag(String tagName) {
        var tag = new Tag(tagName);
        tags.add(tag);
        tag.getUsers().add(this);
    }

    @ManyToMany
    @JoinTable(
            name = "HB_USER_TAGS",
            joinColumns = @JoinColumn(name = "USER_ID"),
            inverseJoinColumns = @JoinColumn(name = "TAG_ID")
    )
    @Builder.Default
    private Set<Tag> tags = new HashSet<>();

//    @OneToOne(mappedBy = "user", cascade = CascadeType.REMOVE)
//    private Profile profile;

    @ManyToMany
    @JoinTable(
            name = "HB_WISHLIST",
            joinColumns = @JoinColumn(name = "USER_ID"),
            inverseJoinColumns = @JoinColumn(name = "PRODUCT_ID")
    )
    private Set<Product> wishlist = new HashSet<>();

    public void addFavouriteProduct(Product product) {
        wishlist.add(product);
    }

    @Override
    public String toString() {
        return getClass().getSimpleName() + "(" +
                "ID = " + ID + ", " +
                "NAME = " + NAME + ", " +
                "EMAIL = " + EMAIL + ", " +
                "PASSWORD = " + PASSWORD + ")";
    }
}
