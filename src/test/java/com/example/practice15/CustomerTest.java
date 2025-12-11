package com.example.practice15;

import com.example.practice15.controller.CustomerController;
import com.example.practice15.model.Customer;
import com.example.practice15.repository.CustomerRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.springframework.ui.ExtendedModelMap;
import org.springframework.ui.Model;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.Mockito.*;

public class CustomerTest {


    @Mock
    private CustomerRepository customerRepository;

    @InjectMocks
    private CustomerController controller;

    @BeforeEach
    void setup() {
        MockitoAnnotations.openMocks(this);
    }

    // --------------------------------------------
    // TEST 1: SAVE
    // --------------------------------------------

    @Test
    void testSaveCustomer() {
        Customer customer = new Customer();
        customer.setCustomerName("Uche");

        Model model = new ExtendedModelMap();   // ✅ provide a real Model
        String result = controller.save(customer, model);

        verify(customerRepository, times(1)).save(customer);
        assertEquals("redirect:/", result);
    }
    // --------------------------------------------
    // TEST 2: EDIT
    // --------------------------------------------


    @Test
    void testEditCustomer() {
        Customer customer = new Customer();
        customer.setCustomerNumber(5);

        when(customerRepository.findById(5)).thenReturn(java.util.Optional.of(customer));

        Model model = new ExtendedModelMap();
        String page = controller.edit(model, 5);

        assertEquals("edit-form", page);
        assertTrue(model.containsAttribute("customer"));
    }

    @Test
    void testDeleteCustomer() {

        String result = controller.delete(3);

        verify(customerRepository, times(1)).deleteById(3);
        assertEquals("redirect:/", result);
    }


}
