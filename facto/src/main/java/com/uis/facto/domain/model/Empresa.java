package com.uis.facto.domain.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Empresa {

    private Long id;
    private String nit;
    private String razonSocial;
    private String direccion;
    private String telefono;
    private String email;
    private String ciudad;
    private String regimen;
}
