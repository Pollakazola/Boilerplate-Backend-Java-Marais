package nl.blitz.java21springboottemplate.entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "customers")
public class Customer {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;

    private String email;

    private LocalDateTime submissionDate;   // <--- this field is required

    public Customer() {
    }

    // GETTERS AND SETTERS

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {               // controller needs this
        return name;
    }

    public void setName(String name) {      // needed for JSON -> object mapping
        this.name = name;
    }

    public String getEmail() {              // controller needs this
        return email;
    }

    public void setEmail(String email) {    // needed for JSON -> object mapping
        this.email = email;
    }

    public LocalDateTime getSubmissionDate() {
        return submissionDate;
    }

    public void setSubmissionDate(LocalDateTime submissionDate) {
        this.submissionDate = submissionDate;   // <--- this fixes your red error
    }
}
