package com.codewithsky.store;

import com.codewithsky.store.PMS.ProductService;
import com.codewithsky.store.entities.*;
import com.codewithsky.store.repositories.CategoriesRepository;
import com.codewithsky.store.repositories.ProductRepository;
import com.codewithsky.store.repositories.UserRepository;
import com.codewithsky.store.services.UserService;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;
import org.springframework.context.ConfigurableApplicationContext;

import java.math.BigDecimal;

@SpringBootApplication
public class StoreApplication {

    public static void main(String[] args) {
        ConfigurableApplicationContext context = SpringApplication.run(StoreApplication.class, args);
        context.getBean(Test.class);
//        var orderService = new OrderService(new JuspayPaymentService());
//        orderService.placeOrder();
//        var orderService = new OrderService();
//        orderService.setPaymentService(new PaypalPaymentService());

//        var orderService = context.getBean(OrderService.class);
//        var orderService1 = context.getBean(OrderService.class);
//        orderService.placeOrder();
//        context.close();

//        var notificationManager = context.getBean(NotificationManager.class);
//        notificationManager.sendNotification("THIS IS STORE APP");

//        var userService = context.getBean(UserService.class);
//        userService.registerUser(new User(1L, "recipient@email.com", "password@123", "sky"));
//        userService.registerUser(new User(1L, "abc@gmail.com", "password@123", "sky"));

//        var productService = context.getBean(ProductService.class);
//        productService.addProduct(new Product(1L, "Mobile", 10000, 5));
//        productService.addProduct(new Product(2L, "Watch", 500, 10));

//        var user = User.builder().ID(1).NAME("SKY").EMAIL("test@gmail.com").PASSWORD("pass@123").build();
//        var address = Address.builder().ID(2).STREET("street").CITY("city is btd").ZIP("364711").build();
//
//        var tag = new Tag("Tag 1");
//
//        user.addAddress(address);
//        System.out.println(user);
//
//        user.addTag("Tag 1");
//        System.out.println(user);
//
//        var profile = Profile.builder().id(1).bio("BIO").build();
//        user.setProfile(profile);
//        profile.setUser(user);
//        System.out.println(user);

//        var ur = context.getBean(UserRepository.class);
//        var user = User.builder().ID(8).NAME("SKY6").EMAIL("test@gmail.com").PASSWORD("pass@123").build();
//        ur.save(user);
//        System.out.println(ur.findById(1).orElseThrow().getEMAIL());
//        ur.findAll().forEach(u -> System.out.println(u.getID()));
//        ur.deleteById(3);

//        var service = context.getBean(UserService.class);
//        service.showEntityState();

//        var service = context.getBean("userStateService", UserService.class);

//        var service = context.getBean("userService", UserService.class);
//        service.showEntityState();
//        service.showRelatedEntities();
//        service.fetchAddress();
//        service.persistRelated();
//        service.deleteRelated();

//        var service = context.getBean(UserService.class);
//        service.manageProduct();
//        service.manageProduct1();
//        service.manageProduct2();
//        service.manageProduct3();
//        service.updateProductPriceUsingCategory();

    }

}
