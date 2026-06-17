package com.example;

import com.example.entity.Customer;
import com.example.entity.Product;
import com.example.repository.CustomerRepository;
import com.example.repository.ProductRepository;
import io.quarkus.runtime.StartupEvent;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.enterprise.event.Observes;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;

@ApplicationScoped
public class DataInitializer {

    @Inject
    CustomerRepository customerRepository;

    @Inject
    ProductRepository productRepository;

    @Transactional
    void onStart(@Observes StartupEvent ev) {
        Customer customer = new Customer();
        customer.setName("Vivek Singh");
        customer.setBalance(100);
        customerRepository.persist(customer);

        Product p1 = new Product();
        p1.setName("Laptop");
        p1.setPrice(80.00);
        productRepository.persist(p1);

        Product p2 = new Product();
        p2.setName("Phone");
        p2.setPrice(50.00);
        productRepository.persist(p2);
    }
}