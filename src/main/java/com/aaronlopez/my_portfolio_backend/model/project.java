package com.aaronlopez.my_portfolio_backend.model;


import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class project {
    private Long id;
    private String title;
    private String description;
    private String imageUrl;
    private String projectUrl;
    private Long personalInfoId;
}
