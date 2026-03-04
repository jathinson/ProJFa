package com.uis.facto.domain.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Factura {

    private Long id;
    private String numero;
    private LocalDateTime fechaEmision;
    private LocalDateTime fechaVencimiento;
    private Cliente cliente;
    private Empresa empresa;
    private Empleado empleado;
    private List<DetalleFactura> detalles;
    private String estado;
    private String formaPago;
    private String observaciones;
    private BigDecimal subtotal;
    private BigDecimal totalDescuentos;
    private BigDecimal totalIva;
    private BigDecimal total;

    public void calcularTotales() {
        if (detalles == null || detalles.isEmpty()) return;

        detalles.forEach(DetalleFactura::calcularTotales);

        this.subtotal = detalles.stream()
                .map(DetalleFactura::getSubtotal)
                .reduce(BigDecimal.ZERO, BigDecimal::add);

        this.totalIva = detalles.stream()
                .map(DetalleFactura::getTotalIva)
                .reduce(BigDecimal.ZERO, BigDecimal::add);

        this.total = this.subtotal.add(this.totalIva);
    }
}
