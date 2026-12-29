package com.example.petclinic.controller;

import com.example.petclinic.model.Vet;
import com.example.petclinic.service.VetService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/vet")
public class VetController {
    private final VetService vetService;

    public VetController(VetService vetService) {
        this.vetService = vetService;
    }

    @PostMapping
    public Vet addVet(@Valid @RequestBody Vet vet) {
        return vetService.addVet(vet);
    }
    @GetMapping
    public List<Vet> getAllVets() {
        return vetService.getAllVets();
    }
    @GetMapping("/{id}")
    public Vet getVetById(@PathVariable String id) {
        return vetService.getVetById(id);
    }
}
