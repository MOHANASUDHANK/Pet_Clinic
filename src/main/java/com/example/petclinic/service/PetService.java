package com.example.petclinic.service;

import com.example.petclinic.model.Pet;
import com.example.petclinic.repository.OwnerRepository;
import com.example.petclinic.repository.PetRepository;
import org.springframework.data.mongodb.core.MongoTemplate;
import org.springframework.data.mongodb.core.query.Update;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

@Service
public class PetService {
    private final PetRepository pets;
    private final OwnerService ownerService;
    private final IdGenerator ids;

    public PetService(PetRepository pets, OwnerService ownerService,IdGenerator ids, MongoTemplate mongo) {
        this.pets = pets;
        this.ownerService = ownerService;
        this.ids = ids;
    }
    public Pet addPet(Pet pet) {
        pet.id=ids.nextId("P");
        Pet saved = pets.save(pet);
        ownerService.addPet(pet.ownerId,pet.id);
        return saved;
    }

    public List<Pet> getPets() {
        return pets.findAll();
    }

    public Pet getPetById(String id) {
        return pets.findById(id).orElse(null);
    }

    public Pet updatePet(Pet pet) {
        Pet old = getPetById(pet.id);
        Pet saved = pets.save(pet);
        if(!saved.ownerId.equals(old.ownerId)){
            ownerService.removePet(old.ownerId,old.id);
            ownerService.addPet(saved.ownerId,saved.id);
        }
        return saved;
    }
    public void deletePetById(String id) {
        Pet pet = getPetById(id);
        pets.deleteById(pet.id);
        ownerService.removePet(pet.ownerId,pet.id);
    }

    public List<Pet> findByOwnerId(String ownerId) {
        return pets.findAll().stream().filter(pet -> ownerId.equals(pet.ownerId)).toList();

    }


}
