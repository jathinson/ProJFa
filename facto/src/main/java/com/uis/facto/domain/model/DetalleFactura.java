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
public class DetalleFactura {

    private Long id;
    private Producto producto;
    private Integer cantidad;
    private BigDecimal precioUnitario;
    private Double descuento;
    private Double iva;
    private BigDecimal subtotal;
    private BigDecimal totalIva;
    private BigDecimal total;

    public void calcularTotales() {
        BigDecimal subtotalBruto = precioUnitario.multiply(BigDecimal.valueOf(cantidad));
        BigDecimal montoDescuento = subtotalBruto.multiply(BigDecimal.valueOf(descuento != null ? descuento / 100 : 0));
        this.subtotal = subtotalBruto.subtract(montoDescuento);
        this.totalIva = this.subtotal.multiply(BigDecimal.valueOf(iva != null ? iva / 100 : 0));
        this.total = this.subtotal.add(this.totalIva);
    }
}
