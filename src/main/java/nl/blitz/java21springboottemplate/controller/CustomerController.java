
/*
1.
What is the goal for Customer right now?

For now, your system needs to do one main thing with customers:

When a user submits the form on your website (name + email),
→ your backend must receive that data and save a Customer in the database.

So the first user flow is:

React form → backend API → save customer in DB.

1.
Controller layer
Receive the HTTP request from the frontend.
Read the JSON body with name and email.
Validate the data (e.g., email not empty).
Call the service layer to create the customer.
 --->
 4.
Controller (again)
Sends a response back to the frontend, for example:
201 Created
The saved customer data (id, name, email, submissionDate).

receive post API
 --->imports
    expect a name and surname (string)
        and expect to receive a post api that is an email ( ending in a valid @gmail.com)

        call the service layer to apply business logic
*/


package nl.blitz.java21springboottemplate.controller;

import nl.blitz.java21springboottemplate.entity.Customer;
import nl.blitz.java21springboottemplate.service.CustomerService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/customer")
public class CustomerController {

    private final CustomerService customerService;

    public CustomerController(CustomerService customerService) {
        this.customerService = customerService;
    }

    // This method:
    // - receives a POST request at /api/customers
    // - reads a Customer from the request body
    // - calls the service to save it
    // - returns 201 CREATED with the saved customer
    @PostMapping
    public ResponseEntity<Customer> createCustomer(@RequestBody Customer customerRequest) {

        // For now: no validation, just pass it to the service.
        Customer createdCustomer = customerService.createCustomer(customerRequest);

        return ResponseEntity.status(HttpStatus.CREATED).body(createdCustomer);
    }
}




