package com.uis.facto.infrastructure.persistence.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "facturas")
public class FacturaEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(unique = true, nullable = false, length = 30)
    private String numero;

    @Column(nullable = false)
    private LocalDateTime fechaEmision;

    private LocalDateTime fechaVencimiento;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "cliente_id", nullable = false)
    private ClienteEntity cliente;

    @Column(length = 20)
    private String nitEmpresa;

    @Column(length = 200)
    private String razonSocialEmpresa;

    @Column(length = 20)
    private String identificacionEmpleado;

    @Column(length = 150)
    private String nombreEmpleado;

    @OneToMany(mappedBy = "factura", cascade = CascadeType.ALL, orphanRemoval = true, fetch = FetchType.LAZY)
    @Builder.Default
    private List<DetalleFacturaEntity> detalles = new ArrayList<>();

    @Column(nullable = false, length = 20)
    private String estado;

    @Column(length = 50)
    private String formaPago;

    @Column(length = 500)
    private String observaciones;

    @Column(precision = 15, scale = 2)
    private BigDecimal subtotal;

    @Column(precision = 15, scale = 2)
    private BigDecimal totalDescuentos;

    @Column(precision = 15, scale = 2)
    private BigDecimal totalIva;

    @Column(precision = 15, scale = 2)
    private BigDecimal total;
}
