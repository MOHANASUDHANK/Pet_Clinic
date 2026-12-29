package com.example.petclinic.controller;

import com.example.petclinic.model.Owner;
import com.example.petclinic.model.Pet;
import com.example.petclinic.repository.PetRepository;
import com.example.petclinic.service.OwnerService;
import com.example.petclinic.service.PetService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/owner")

public class OwnerController {
    private final PetService petService;
    private final OwnerService ownerService;

    public OwnerController(PetService petService, OwnerService ownerService) {
        this.petService = petService;
        this.ownerService = ownerService;
    }

    @GetMapping
    public List<Owner> getOwners() {
        return ownerService.getOwners();
    }

    @PostMapping
    public Owner addOwner(@Valid @RequestBody Owner owner) {
        return ownerService.addOwner(owner);
    }

    @GetMapping("/{id}")
    public Owner getOwnerById(@PathVariable String id) {
        return ownerService.getOwnerById(id);
    }

    @GetMapping("/{id}/pets")
    public List<Pet> getPetsByOwnerId(@PathVariable String id) {
        return petService.findByOwnerId(id);
    }

}
