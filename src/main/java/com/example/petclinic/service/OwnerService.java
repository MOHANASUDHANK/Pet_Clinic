package com.example.petclinic.service;

import com.example.petclinic.model.Owner;
import com.example.petclinic.model.Pet;
import com.example.petclinic.repository.OwnerRepository;
import org.springframework.data.mongodb.core.MongoTemplate;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
public class OwnerService {
    private final OwnerRepository owners;
    private final IdGenerator ids;
//    private final PetService petService;

    public OwnerService(OwnerRepository owners,
//                        PetService petService,
                        IdGenerator ids) {
        this.ids=ids;
//        this.petService=petService;
        this.owners=owners;
    }

    public Owner addOwner(Owner owner){
        owner.id = ids.nextId("O");
        owners.save(owner);
        return owner;
    }
    public List<Owner> getOwners(){
        return owners.findAll();
    }
    public Owner getOwnerById(String id){
        return owners.findById(id).orElseThrow(() ->
                new ResponseStatusException(HttpStatus.NOT_FOUND, "Owner not found"));
    }
    public void addPet(String ownerId, String petId){
        Owner owner = getOwnerById(ownerId);
        owner.petIds.add(petId);
        owners.save(owner);
    }
    public void removePet(String ownerId, String petId){
        Owner owner = getOwnerById(ownerId);
        owner.petIds.remove(petId);
        owners.save(owner);
    }

//    public List<Pet> findPetsByOwnerId(String ownerId){
//        return petService.findByOwnerId(ownerId);
//    }
}

