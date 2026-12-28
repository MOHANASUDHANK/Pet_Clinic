package com.example.petclinic.model;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.LocalDate;

@Document("pets")
public class Pet {
    @Id
    public String id;
    public String name;
    public String ownerId;
    public String type;
    public LocalDate birthDate;
    

}
