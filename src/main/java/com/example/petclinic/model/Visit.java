package com.example.petclinic.model;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.LocalDate;

@Document("visits")
public class Visit {
    @Id
    public String id;
    public String petId;
    public String vetId;
    public LocalDate scheduledAt;
    public String complaint;
    public String status;


}
