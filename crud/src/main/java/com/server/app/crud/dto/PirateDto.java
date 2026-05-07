package com.server.app.crud.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class PirateDto {

    private String name;

    private Double bounty;

    private String crew;

    private Boolean isAlive;
}