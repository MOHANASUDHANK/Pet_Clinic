package com.example.petclinic.repository;

import com.example.petclinic.model.Vet;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface VetRepository extends MongoRepository<Vet,String> {
}
