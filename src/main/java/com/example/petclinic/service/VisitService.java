package com.example.petclinic.service;

import com.example.petclinic.model.Visit;
import com.example.petclinic.repository.VisitRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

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
        vetService.getVetById(visit.vetId);
        petService.getPetById(visit.petId);
        visit.id = ids.nextId("A");
        visit.status = "BOOKED";
        return visits.save(visit);
    }

    public List<Visit> getVisits(){
        return visits.findAll();
    }

    public Visit getVisitById(String id){
        return visits.findById(id).orElseThrow(()->(new ResponseStatusException(HttpStatus.NOT_FOUND,"Visit not found")));
    }

    public List<Visit> getVisitsByPet(String petId){
        return visits.findByPetId(petId);
    }

    public Visit changeStatus(String id,String status){
        if (status==null || status.isEmpty()){
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST,"Status cannot be empty");
        }
        Visit visit = visits.findById(id).orElseThrow(()->(new ResponseStatusException(HttpStatus.NOT_FOUND,"Visit not found")));
        visit.status = status;
        return visits.save(visit);
    }

}

