package com.aaronlopez.my_portfolio_backend.rest;


import com.aaronlopez.my_portfolio_backend.model.Experience;
import com.aaronlopez.my_portfolio_backend.service.IExperienceService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/experience")
public class ExperienceController {

    private final IExperienceService experienceService;

    public ExperienceController(IExperienceService experienceService) {
        this.experienceService = experienceService;
    }

    @GetMapping
    public List<Experience> findAll(){
        return this.experienceService.findAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Experience> findById(@PathVariable Long id){

        return experienceService.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public void deleteById(@PathVariable Long id){
        this.experienceService.deleteById(id);
    }

    @PostMapping
    public Experience save(@RequestBody Experience experience){
        return this.experienceService.save(experience);
    }

    @PutMapping("/{id}")
    public Experience update(@PathVariable Long id, @RequestBody Experience experience){
        experience.setId(id);
        return this.experienceService.save(experience);
    }
}
