package com.example.petclinic.controller;

import com.example.petclinic.model.Pet;
import com.example.petclinic.repository.PetRepository;
import com.example.petclinic.service.PetService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/pet")
public class PetController {

    private final PetService petService;
    public PetController(PetService petService) {
        this.petService = petService;
    }
    @GetMapping
    public List<Pet> getPets() {
        return petService.getPets();
    }
    @PostMapping
    public Pet addPet(@Valid @RequestBody Pet pet) {
        return petService.addPet(pet);
    }

    @GetMapping("/{id}")
    public Pet getPetById(@PathVariable String id) {
        return petService.getPetById(id);
    }
    @PutMapping("/{id}")
    public Pet updatePet(@PathVariable String id,@Valid @RequestBody Pet pet) {
        pet.id=id;
        return petService.updatePet(pet);
    }

    @DeleteMapping("/{id}")
    public void deletePet(@PathVariable String id) {
        petService.deletePetById(id);
    }

}
