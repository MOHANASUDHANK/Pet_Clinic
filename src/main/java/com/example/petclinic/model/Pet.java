package com.example.petclinic.model;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.PastOrPresent;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.LocalDate;

@Document("pets")
public class Pet {
    @Id
    public String id;
    @NotBlank(message = "Name is required")
    public String name;
    @NotBlank(message = "Owner Id is required")
    public String ownerId;
    @NotBlank(message = "Pet type is required")
    public String type;
    @PastOrPresent(message = "Invalid date of birth")
    public LocalDate birthDate;

}
