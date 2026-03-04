package com.uis.facto.domain.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Empleado {

    private Long id;
    private String identificacion;
    private String nombre;
    private String apellido;
    private String cargo;
    private String email;
}
