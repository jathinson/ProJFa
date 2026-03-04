package com.uis.facto.domain.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Producto {

    private Long id;
    private String codigo;
    private String nombre;
    private String descripcion;
    private BigDecimal precioUnitario;
    private Double iva;
    private String unidadMedida;
}
