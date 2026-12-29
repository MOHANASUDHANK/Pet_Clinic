package com.example.petclinic.model;

import jakarta.validation.constraints.NotBlank;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Document("vets")
public class Vet {
 @Id
 public String id;
 @NotBlank(message = "User Id is required")
 public String userId;
 public String licenseNumber;
 public String specialty;
}
