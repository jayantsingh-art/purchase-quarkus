package com.example.service;

import com.example.entity.Customer;
import com.example.entity.CustomerOrder;
import com.example.entity.Product;
import com.example.repository.CustomerRepository;
import com.example.repository.OrderRepository;
import com.example.repository.ProductRepository;
import com.example.service.exception.InsufficientFundsException;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;

@ApplicationScoped
public class PurchaseService {

    @Inject
    CustomerRepository customerRepository;

    @Inject
    ProductRepository productRepository;

    @Inject
    OrderRepository orderRepository;

    @Transactional
    public void purchaseProduct(Long customerId, Long productId) {
        Customer customer = customerRepository.findByIdOptional(customerId)
            .orElseThrow(() -> new RuntimeException("Customer not found"));

        Product product = productRepository.findByIdOptional(productId)
            .orElseThrow(() -> new RuntimeException("Product not found"));

        if (customer.getBalance() < product.getPrice()) {
            throw new InsufficientFundsException("Insufficient funds for the purchase");
        }

        customer.setBalance(customer.getBalance() - product.getPrice());
        // No save() needed - Panache auto-persists within transaction

        CustomerOrder order = new CustomerOrder();
        order.setCustomer(customer);
        order.setProduct(product);
        orderRepository.persist(order);
    }
}