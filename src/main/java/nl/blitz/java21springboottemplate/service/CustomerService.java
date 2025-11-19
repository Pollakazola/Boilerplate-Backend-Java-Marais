/*
2.
Service layer
Apply business logic (if any).
Create a Customer object (the entity).
Call the repository to save it.
Return the saved Customer to the controller.
 */

package nl.blitz.java21springboottemplate.service;

import nl.blitz.java21springboottemplate.entity.Customer;
import nl.blitz.java21springboottemplate.repository.CustomerRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
public class CustomerService {

    private final CustomerRepository customerRepository;

    public CustomerService(CustomerRepository customerRepository) {
        this.customerRepository = customerRepository;
    }

    // This method:
    // - receives the customer from the controller
    // - sets the submission date
    // - saves it using the repository
    // - returns the saved customer
    public Customer createCustomer(Customer customerRequest) {
        customerRequest.setSubmissionDate(LocalDateTime.now());
        return customerRepository.save(customerRequest);
    }
}
