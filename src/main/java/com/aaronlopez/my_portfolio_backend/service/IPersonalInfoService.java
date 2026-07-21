package com.aaronlopez.my_portfolio_backend.service;

import com.aaronlopez.my_portfolio_backend.model.PersonalInfo;

import java.util.List;
import java.util.Optional;

public interface IPersonalInfoService {


    PersonalInfo save(PersonalInfo personalInfo);

    Optional<PersonalInfo> findByid(Long id);

    List<PersonalInfo> findAll();

    void deleteById(Long id);
}
