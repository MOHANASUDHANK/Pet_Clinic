package com.example.petclinic.service;

import com.example.petclinic.model.Vet;
import com.example.petclinic.repository.VetRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
public class VetService {
    private final VetRepository vets;
    private final IdGenerator ids;

    public VetService(VetRepository vets, IdGenerator ids) {
        this.vets = vets;
        this.ids = ids;
    }

    public Vet addVet(Vet vet){
        vet.id=ids.nextId("V");
        return vets.save(vet);
    }
    public List<Vet> getAllVets(){
        return vets.findAll();
    }
    public Vet getVetById(String id){
        return vets.findById(id).orElseThrow(() ->
                new ResponseStatusException(HttpStatus.NOT_FOUND, "Vet not found"));
    }
}
