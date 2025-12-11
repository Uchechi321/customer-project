package com.example.practice15.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import lombok.Data;

@Entity
@Data
public class Customer {

    @Id
    private int customerNumber;
    private String customerName;
    private double deposit;
    private int years;
    private String savingsType;

}
