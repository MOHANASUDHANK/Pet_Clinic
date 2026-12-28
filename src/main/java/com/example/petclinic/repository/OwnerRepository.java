package com.example.petclinic.repository;

import com.example.petclinic.model.Owner;
import com.example.petclinic.model.Pet;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.List;

public interface OwnerRepository extends MongoRepository<Owner, String> {

}
