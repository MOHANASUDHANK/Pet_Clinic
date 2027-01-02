package com.example.petclinic.model;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.LocalDate;

@Document("visits")
public class Visit {

    @Id
    public String id;

    @NotBlank(message = "Pet Id is required")
    public String petId;

    @NotBlank(message = "Vet Id is required")
    public String vetId;

    @NotNull(message = "Schedule time is required")
    public LocalDate scheduledAt;

    public String complaint;

    @NotBlank(message = "status Id is required")
    @Pattern(regexp = "BOOKED|COMPLETED|CANCELLED")
    public String status;

}
