package com.example.petclinic.controller;

import com.example.petclinic.model.Visit;
import com.example.petclinic.service.VisitService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/visit")
public class VisitController {

    private final VisitService visitService;

    public VisitController(VisitService visitService) {
        this.visitService = visitService;
    }

    @GetMapping
    public List<Visit> getVisits(){
        return visitService.getVisits();
    }

    @PostMapping
    public Visit bookVisit(@RequestBody Visit visit){
        return visitService.bookVisit(visit);
    }

    @GetMapping("/{id}")
    public Visit getVisit(@PathVariable String id){
        return visitService.getVisitById(id);
    }

    @GetMapping("/pet/{petId}")
    public List<Visit> getVisitsByPet(@PathVariable String petId){
        return visitService.getVisitsByPet(petId);
    }
    @PostMapping("/{id}/status")
    public Visit changeStatus(@PathVariable String id, @RequestParam String status){
        return visitService.changeStatus(id, status);
    }
}
