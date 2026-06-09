package com.aaronlopez.my_portfolio_backend.model;


import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class PersonalInfo {

    private Long id;

    @NotBlank(message = "El nombre no puede estar vacio")
    private String firstName;

    @NotBlank
    private String lastName;

    @NotBlank
    private String title;
    @NotBlank
    private String profileDescription;
    @NotBlank
    private String profileImageUrl;
    @Min(value = 0 ,message = "Los años de experiencia no pueden ser negativos")
    private Integer yearsOfExperience;

    @Email(message = "El correo electrónico no es válido")
    private String email;

    @NotBlank(message = "El número de teléfono no puede estar vacio")
    private String phoneNumber;
    private String linkedInUrl;
    private String githubUrl;
}
