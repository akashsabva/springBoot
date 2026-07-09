package com.codewithsky.store.services;

import com.codewithsky.store.entities.*;
import com.codewithsky.store.repositories.*;
import jakarta.persistence.EntityManager;
import jakarta.persistence.Table;
import jakarta.transaction.Transactional;
import lombok.AllArgsConstructor;
import lombok.Data;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.Date;
import java.util.List;


@AllArgsConstructor
@Service("userService")
public class UserService {
    private final UserRepository ur;
    private final ProfileRepository pr;
    private final AddressRepository addressRepository;
    private final EntityManager entityManager;
    private final ProductRepository productRepository;
    private final CategoriesRepository categoriesRepository;

    @Transactional
    public void showEntityState() {

        var user = User.builder().ID(10).NAME("SKY6").EMAIL("test@gmail.com").PASSWORD("pass@123").build();

        if(entityManager.contains(user))
            System.out.println("PERSISTENT");
        else
            System.out.println("TRANSIENT / DETACHED");

        ur.save(user);

        if(entityManager.contains(user))
            System.out.println("PERSISTENT");
        else
            System.out.println("TRANSIENT / DETACHED");

    }

    @Transactional
    public void showRelatedEntities() {
        var profile = pr.findById(5).orElseThrow();
        System.out.println(profile.getUser().getNAME());
    }

    public void fetchAddress() {
        var address = addressRepository.findById(1).orElseThrow();
    }

    public void persistRelated() {
        var user = User.builder().ID(12).NAME("PRSIST_RELATED").EMAIL("abc@gmail.com").PASSWORD("12345").build();
        var address = Address.builder().ID(1).STREET("SWNRYNNGGR").CITY("BTD").ZIP("364710").build();
        user.addAddress(address);
        ur.save(user);
    }

    @Transactional
    public void deleteRelated() {
//        ur.deleteById(10);
        var user = ur.findById(5).orElseThrow();
        var address = user.getAddresses().getFirst();
        user.removeAddress(address);
    }

    public void manageProduct() {
        var category = Category.builder().NAME("Home Items").build();
        var product = Product.builder().NAME("Fan").PRICE(BigDecimal.valueOf(3200)).category(category).build();

        productRepository.save(product);
    }

    @Transactional
    public void manageProduct1() {
        var category = categoriesRepository.findById(43).orElseThrow();
        var product = Product.builder().NAME("Product 2").PRICE(BigDecimal.valueOf(15.99)).category(category).build();

        productRepository.save(product);
    }

    @Transactional
    public void manageProduct2() {
        var user = ur.findById(1).orElseThrow();
        var products = productRepository.findAll();
        products.forEach(user::addFavouriteProduct);
    }

    @Transactional
    public void manageProduct3() {
        ur.deleteById(1);
    }

    @Transactional
    public void updateProductPriceUsingCategory() {
        productRepository.updatePriceByCategory(BigDecimal.valueOf(24.99) ,43);
    }
}
