package com.aaronlopez.my_portfolio_backend.rest;


import com.aaronlopez.my_portfolio_backend.model.PersonalInfo;
import com.aaronlopez.my_portfolio_backend.service.IPersonalInfoService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/personal-info")
public class PersonalInfoTestController {

    private final IPersonalInfoService personalInfoService;

    public PersonalInfoTestController(IPersonalInfoService personalInfoService) {
        this.personalInfoService = personalInfoService;
    }

    @GetMapping("/all")
    public List<PersonalInfo> getAllPersonalInfo(){
        return personalInfoService.findAll();
    }

    @GetMapping("/test")
    public String testEndpoint() {
        return "Personal Info API is working!";
    }

    @GetMapping("/{id}")
    public PersonalInfo getPersonalInfoById(@PathVariable Long id){
         Optional<PersonalInfo> info = personalInfoService.findByid(id);
        if (info.isPresent()) {
            return info.get();
        }else{
            throw new ResponseStatusException(HttpStatus.NOT_FOUND,"\"Informacion personal no disponible en el ID: \""+id);
        }
    }

    @PostMapping
    public ResponseEntity<PersonalInfo> createPersonalInfo(@RequestBody PersonalInfo personalInfo){
        PersonalInfo newPersonalInfo = personalInfoService.save(personalInfo);
        return new ResponseEntity<>(newPersonalInfo,HttpStatus.CREATED);
    }

    @PostMapping("{id}")
    public PersonalInfo update(@PathVariable Long id,@RequestBody PersonalInfo personalInfo){
        personalInfo.setId(id);
        return personalInfoService.save(personalInfo);
    }

    @DeleteMapping("/{id}")
    public void deleteBYID(@PathVariable Long id){
        personalInfoService.deleteById(id);
    }



}
