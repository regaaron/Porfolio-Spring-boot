package com.aaronlopez.my_portfolio_backend.service;

import com.aaronlopez.my_portfolio_backend.model.Education;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;


@Service
@RequiredArgsConstructor
public class EducationService implements IEducationService{

    private final IEducationService educationService;


    @Override
    public Education save(Education education) {
        //validar la fecha de inicio y fin
        if (education.getStartDate() == null) {
           throw new IllegalArgumentException("La fecha de inicio no puede ser nula");
        }

        if (education.getEndDate() == null){
            throw new IllegalArgumentException("La fecha de fin no puede ser nula");
        }

        if(education.getStartDate().isAfter(education.getEndDate())){
            throw new IllegalArgumentException("La fecha de inicio no puede ser posterior a la fecha de fin");
        }


        return educationService.save(education);
    }

    @Override
    public Optional<Education> findById(Long id) {
        return educationService.findById(id);
    }

    @Override
    public List<Education> findAll() {
        return educationService.findAll();
    }

    @Override
    public void deleteById(Long id) {
        educationService.deleteById(id);
    }

    @Override
    public List<Education> findByPersonalInfoId(Long personalInfoId) {
        return educationService.findByPersonalInfoId(personalInfoId);
    }
}
