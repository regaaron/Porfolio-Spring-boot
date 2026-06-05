package com.aaronlopez.my_portfolio_backend.service;

import com.aaronlopez.my_portfolio_backend.model.Education;
import com.aaronlopez.my_portfolio_backend.repository.IEducationRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;


@Service
@RequiredArgsConstructor
public class EducationService implements IEducationService{

    private final IEducationRepository educationRepository;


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


        return educationRepository.save(education);
    }

    @Override
    public Optional<Education> findById(Long id) {
        return educationRepository.findById(id);
    }

    @Override
    public List<Education> findAll() {
        return educationRepository.findAll();
    }

    @Override
    public void deleteById(Long id) {
        educationRepository.deleteById(id);
    }

    @Override
    public List<Education> findByPersonalInfoId(Long personalInfoId) {
        return educationRepository.findByPersonalInfoId(personalInfoId);
    }
}
