package com.example.petclinic.repository;

import com.example.petclinic.model.Vet;
import com.example.petclinic.model.Visit;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.List;

public interface VisitRepository extends MongoRepository<Visit,String> {
    List<Visit> findByPetId(String petId);
}
