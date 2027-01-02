package com.example.petclinic.model;

import jakarta.validation.constraints.*;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Document("users")
public class User {

    @Id
    public String id;

    @NotBlank(message = "Name is required")
    public String name;

    @Email(message = "Invalid Email")
    public String email;

    @Pattern(regexp = "\\d{10}",message="Invalid mobile number")
    public String phone;

    public String address;

    @NotNull(message = "Role is required")
    @Pattern(regexp = "ADMIN|VET|OWNER" ,message="Role must be OWNER, VET or ADMIN")
    public String role;

}
