package com.example.petclinic.model;

import com.fasterxml.jackson.annotation.JsonProperty;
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

    @Size(min = 8,max = 64,message = "Password must be 8 to 64 characters")
    @JsonProperty(access = JsonProperty.Access.WRITE_ONLY)
    public String password;

    @Pattern(regexp = "\\d{10}",message="Invalid mobile number")
    public String phone;

    public String address;

    @NotNull(message = "Role is required")
    @Pattern(regexp = "ADMIN|VET|OWNER" ,message="Role must be OWNER, VET or ADMIN")
    public String role;

}
