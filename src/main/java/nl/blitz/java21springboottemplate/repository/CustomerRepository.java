/*
3.
Repository layer
Talks to the database via JPA.
Takes the Customer object and persists it in the DB.
Returns the saved object with its generated id.
 */

package nl.blitz.java21springboottemplate.repository;

import nl.blitz.java21springboottemplate.entity.Customer;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CustomerRepository extends JpaRepository<Customer, Long> {
    // For now we do not need to add anything here.
    // JpaRepository already gives us:
    // - save(...)
    // - findById(...)
    // - findAll()
    // - deleteById(...)
}
