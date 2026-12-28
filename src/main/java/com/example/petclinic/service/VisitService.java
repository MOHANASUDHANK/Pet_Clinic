package com.example.petclinic.service;

import com.example.petclinic.model.Pet;
import com.example.petclinic.model.Visit;
import com.example.petclinic.repository.VisitRepository;
import org.apache.catalina.LifecycleState;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class VisitService {
    private final VetService vetService;
    private final PetService petService;
    private final IdGenerator ids;
    private final VisitRepository visits;

    public VisitService(VetService vetService, PetService petService, IdGenerator ids, VisitRepository visits) {
        this.vetService = vetService;
        this.petService = petService;
        this.ids = ids;
        this.visits = visits;
    }

    public Visit bookVisit(Visit visit) {
        visit.id = ids.nextId("A");
        visit.status = "BOOKED";
        return visits.save(visit);
    }

    public List<Visit> getVisits(){
        return visits.findAll();
    }

    public Visit getVisitById(String id){
        return visits.findById(id).orElse(null);
    }

    public List<Visit> getVisitsByPet(String petId){
        return visits.findByPetId(petId);
    }

    public Visit changeStatus(String id,String status){
        Visit visit = visits.findById(id).orElse(null);
        visit.status = status;
        return visits.save(visit);
    }
}

