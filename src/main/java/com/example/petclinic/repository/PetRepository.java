package com.example.petclinic.repository;

import com.example.petclinic.model.Pet;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.List;

public interface PetRepository extends MongoRepository<Pet, String> {
    public List<Pet> findByOwnerId(String ownerId);
}
