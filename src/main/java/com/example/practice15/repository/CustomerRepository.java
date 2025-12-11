package com.example.practice15.repository;

import com.example.practice15.model.Customer;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CustomerRepository extends JpaRepository<Customer, Integer> {

    boolean existsByCustomerNumber(int customerNumber);
}
