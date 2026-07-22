package com.aaronlopez.my_portfolio_backend.model;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PastOrPresent;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;


@Data
@AllArgsConstructor
@NoArgsConstructor
public class Experience {
    private Long id;

    @NotBlank(message = "El título del trabajo no puede estar vacio")
    private String jobTitle;

    @NotBlank(message = "El nombre de la empresa no puede estar vacio")
    private String companyName;

    @NotNull(message = "La Fecha de inicio no puede estar vacia")
    @PastOrPresent(message = "La fecha de inicio no puede ser futura")
    private LocalDate startDate;

    @PastOrPresent(message = "La fecha de fin no puede ser futura")
    private LocalDate endDate;

    @NotBlank(message = "La descripción no puede estar vacia")
    private String description;
    private Long personalInfoId;
}
