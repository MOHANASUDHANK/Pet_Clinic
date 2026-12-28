package com.example.petclinic.model;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Document("users")
public class User {
    @Id
    public String id;
    public String name;
    public String email;
    public String phone;
    public String address;
    public String role;

}
