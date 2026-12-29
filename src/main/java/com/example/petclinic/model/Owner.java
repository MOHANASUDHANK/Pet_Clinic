package com.example.petclinic.model;

import jakarta.validation.constraints.NotBlank;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

@Document("owners")
public class Owner {
    @Id
    public String id;
    @NotBlank(message = "User Id is required")
    public String userId;
    public Set<String> petIds = new HashSet<>();
}
