package com.example.petclinic.model;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Document("vets")
public class Vet {
 @Id
 public String id;
 public String userId;
 public String licenseNumber;
 public String specialty;
}
