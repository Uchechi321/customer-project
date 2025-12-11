package com.example.practice15.model;

import lombok.Data;

@Data
public class Project {

    private int year;
    private double startingAmount;
    private double interest;
    private double endingBalance;

    public Project(int year, double startingAmount, double interest, double endingBalance) {
        this.year = year;
        this.startingAmount = startingAmount;
        this.interest = interest;
        this.endingBalance = endingBalance;
    }

}
