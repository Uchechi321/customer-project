package com.example.practice15.controller;

import com.example.practice15.model.Customer;
import com.example.practice15.model.Project;
import com.example.practice15.repository.CustomerRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

import java.util.ArrayList;
import java.util.List;

@Controller
public class CustomerController {

    @Autowired
    CustomerRepository customerRepository;

    @GetMapping("/")
    public String index(Model model) {
       model.addAttribute("customers", customerRepository.findAll());
       return "customer";
    }

    @GetMapping("/add")
    public String add(Model model) {
        model.addAttribute("customer", new Customer());
        return "add-form";
    }

    @PostMapping("/save")
    public String save(@ModelAttribute Customer customer, Model model) {
        if(customerRepository.existsByCustomerNumber( customer.getCustomerNumber() )) {
            model.addAttribute("error", "The record you are trying to add is already existing. Choose a different customer number");
            return "add-form";
        }
        customerRepository.save(customer);
        return "redirect:/";
    }

    @GetMapping("/edit/{id}")
    public String edit(Model model, @PathVariable int id) {
        Customer customer = customerRepository.findById(id) .orElseThrow(() -> new IllegalArgumentException("Invalid ID"));
        model.addAttribute("customer", customer);
        model.addAttribute("customers", customerRepository.findAll());
        return "edit-form";
    }

    @PostMapping("/update/{id}")
    public String update(@PathVariable int id, @ModelAttribute Customer customer, Model model) {
        customerRepository.save(customer);
        return "redirect:/";
    }

    @GetMapping("/delete/{id}")
    public String delete(@PathVariable int id) {
        customerRepository.deleteById(id);
        return "redirect:/";
    }

    @GetMapping("/project/{id}")
    public String project(Model model, @PathVariable int id) {
        Customer customer = customerRepository.findById(id).orElseThrow(() -> new IllegalArgumentException("Invalid ID"));

        model.addAttribute("customer", customer);

        double rate = customer.getSavingsType().equals("Deluxe") ? 0.10 : 0.08;
        double amount = customer.getDeposit();

        List<Project> table = new ArrayList<>();

        for(int y = 1; y <= customer.getYears(); y++) {

            double interest = amount * rate;
            double endingBalance = amount + rate;

            table.add(new Project(y, amount, interest, endingBalance));

            amount = endingBalance;
        }

        model.addAttribute("table", table);
        return "project";
    }
}
