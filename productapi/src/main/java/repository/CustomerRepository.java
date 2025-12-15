package com.example.productapi.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.productapi.entity.Customer;

public interface CustomerRepository extends JpaRepository<Customer, Long> {
}
