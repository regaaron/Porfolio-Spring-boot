package com.aaronlopez.my_portfolio_backend.service;

import com.aaronlopez.my_portfolio_backend.model.Experience;
import com.aaronlopez.my_portfolio_backend.repository.IExperienceRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class ExperienceServiceImpl implements IExperienceService {

    private final IExperienceRepository experienceRepository;


    @Override
    public List<Experience> findAll() {
        return experienceRepository.findAll();
    }

    @Override
    public Optional<Experience> findById(Long id) {
        return experienceRepository.findById(id);
    }

    @Override
    public Experience save(Experience experience) {
        //validacion de fechas
        if (experience.getStartDate() == null) {
            throw new IllegalArgumentException("La fecha de inicio no puede ser nula");
        }
        if (experience.getEndDate() == null){
            throw new IllegalArgumentException("La fecha de fin no puede ser nula");
        }
        if(experience.getStartDate().isAfter(experience.getEndDate())){
            throw new IllegalArgumentException("La fecha de inicio no puede ser posterior a la fecha de fin");
        }

        //validacion de jobtitle y companyName
        if (experience.getJobTitle() == null || experience.getJobTitle().isEmpty()) {
            throw new IllegalArgumentException("El título del trabajo no puede ser nulo o vacío");
        }
        if (experience.getCompanyName() == null || experience.getCompanyName().isEmpty()) {
            throw new IllegalArgumentException("El nombre de la empresa no puede ser nulo o vacío");
        }
        return experienceRepository.save(experience);
    }

    @Override
    public void deleteById(Long id) {
        experienceRepository.deleteById(id);
    }

    @Override
    public List<Experience> findByPersonalInfoId(Long personalInfoId) {
        return experienceRepository.findByPersonalInfoId(personalInfoId);
    }
}
