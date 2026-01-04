package com.codegym.model;

import jakarta.validation.constraints.*;

public class User {

    @NotEmpty(message = "Firstname is required")
    @Size(min = 5, max = 45, message = "Firstname must be 5-45 characters")
    private String firstName;

    @NotEmpty(message = "Lastname is required")
    @Size(min = 5, max = 45, message = "Lastname must be 5-45 characters")
    private String lastName;

    @Min(value = 18, message = "Age must be >= 18")
    private int age;

    @Email(message = "Invalid email format")
    @NotEmpty(message = "Email is required")
    private String email;

    @Pattern(regexp = "^(0)([0-9]{9,10})$", message = "Invalid phone number")
    private String phone;

    public User() {}

    // Getters & Setters
    public String getFirstName() { return firstName; }
    public void setFirstName(String firstName) { this.firstName = firstName; }

    public String getLastName() { return lastName; }
    public void setLastName(String lastName) { this.lastName = lastName; }

    public int getAge() { return age; }
    public void setAge(int age) { this.age = age; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getPhone() { return phone; }
    public void setPhone(String phone) { this.phone = phone; }
}
