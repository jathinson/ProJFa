package com.uis.facto.infrastructure.mapper;

import com.uis.facto.domain.model.*;
import com.uis.facto.infrastructure.persistence.entity.ClienteEntity;
import com.uis.facto.infrastructure.persistence.entity.DetalleFacturaEntity;
import com.uis.facto.infrastructure.persistence.entity.FacturaEntity;
import org.springframework.stereotype.Component;

import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;

@Component
public class FacturaMapper {

    // ──── Factura ────────────────────────────────────────────────────────────

    public Factura toDomain(FacturaEntity entity) {
        if (entity == null) return null;

        return Factura.builder()
                .id(entity.getId())
                .numero(entity.getNumero())
                .fechaEmision(entity.getFechaEmision())
                .fechaVencimiento(entity.getFechaVencimiento())
                .cliente(toDomain(entity.getCliente()))
                .empresa(buildEmpresa(entity))
                .empleado(buildEmpleado(entity))
                .detalles(toDetallesDomain(entity.getDetalles(), entity))
                .estado(entity.getEstado())
                .formaPago(entity.getFormaPago())
                .observaciones(entity.getObservaciones())
                .subtotal(entity.getSubtotal())
                .totalDescuentos(entity.getTotalDescuentos())
                .totalIva(entity.getTotalIva())
                .total(entity.getTotal())
                .build();
    }

    public FacturaEntity toEntity(Factura domain) {
        if (domain == null) return null;

        FacturaEntity entity = FacturaEntity.builder()
                .id(domain.getId())
                .numero(domain.getNumero())
                .fechaEmision(domain.getFechaEmision())
                .fechaVencimiento(domain.getFechaVencimiento())
                .cliente(toEntity(domain.getCliente()))
                .estado(domain.getEstado())
                .formaPago(domain.getFormaPago())
                .observaciones(domain.getObservaciones())
                .subtotal(domain.getSubtotal())
                .totalDescuentos(domain.getTotalDescuentos())
                .totalIva(domain.getTotalIva())
                .total(domain.getTotal())
                .build();

        if (domain.getEmpresa() != null) {
            entity.setNitEmpresa(domain.getEmpresa().getNit());
            entity.setRazonSocialEmpresa(domain.getEmpresa().getRazonSocial());
        }
        if (domain.getEmpleado() != null) {
            entity.setIdentificacionEmpleado(domain.getEmpleado().getIdentificacion());
            entity.setNombreEmpleado(domain.getEmpleado().getNombre() + " " + domain.getEmpleado().getApellido());
        }

        if (domain.getDetalles() != null) {
            List<DetalleFacturaEntity> detallesEntity = domain.getDetalles().stream()
                    .map(d -> toDetalleEntity(d, entity))
                    .collect(Collectors.toList());
            entity.setDetalles(detallesEntity);
        }

        return entity;
    }

    public List<Factura> toDomainList(List<FacturaEntity> entities) {
        if (entities == null) return Collections.emptyList();
        return entities.stream().map(this::toDomain).collect(Collectors.toList());
    }

    // ──── Cliente ────────────────────────────────────────────────────────────

    public Cliente toDomain(ClienteEntity entity) {
        if (entity == null) return null;
        return Cliente.builder()
                .id(entity.getId())
                .identificacion(entity.getIdentificacion())
                .nombre(entity.getNombre())
                .apellido(entity.getApellido())
                .email(entity.getEmail())
                .telefono(entity.getTelefono())
                .direccion(entity.getDireccion())
                .ciudad(entity.getCiudad())
                .build();
    }

    public ClienteEntity toEntity(Cliente domain) {
        if (domain == null) return null;
        return ClienteEntity.builder()
                .id(domain.getId())
                .identificacion(domain.getIdentificacion())
                .nombre(domain.getNombre())
                .apellido(domain.getApellido())
                .email(domain.getEmail())
                .telefono(domain.getTelefono())
                .direccion(domain.getDireccion())
                .ciudad(domain.getCiudad())
                .build();
    }

    // ──── Detalle ────────────────────────────────────────────────────────────

    private DetalleFactura toDomain(DetalleFacturaEntity entity, FacturaEntity facturaEntity) {
        if (entity == null) return null;
        Producto producto = Producto.builder()
                .codigo(entity.getCodigoProducto())
                .nombre(entity.getNombreProducto())
                .precioUnitario(entity.getPrecioUnitario())
                .iva(entity.getIva())
                .build();

        return DetalleFactura.builder()
                .id(entity.getId())
                .producto(producto)
                .cantidad(entity.getCantidad())
                .precioUnitario(entity.getPrecioUnitario())
                .descuento(entity.getDescuento())
                .iva(entity.getIva())
                .subtotal(entity.getSubtotal())
                .totalIva(entity.getTotalIva())
                .total(entity.getTotal())
                .build();
    }

    private List<DetalleFactura> toDetallesDomain(List<DetalleFacturaEntity> entities, FacturaEntity facturaEntity) {
        if (entities == null) return Collections.emptyList();
        return entities.stream().map(e -> toDomain(e, facturaEntity)).collect(Collectors.toList());
    }

    private DetalleFacturaEntity toDetalleEntity(DetalleFactura domain, FacturaEntity factura) {
        return DetalleFacturaEntity.builder()
                .id(domain.getId())
                .factura(factura)
                .codigoProducto(domain.getProducto() != null ? domain.getProducto().getCodigo() : null)
                .nombreProducto(domain.getProducto() != null ? domain.getProducto().getNombre() : "")
                .cantidad(domain.getCantidad())
                .precioUnitario(domain.getPrecioUnitario())
                .descuento(domain.getDescuento())
                .iva(domain.getIva())
                .subtotal(domain.getSubtotal())
                .totalIva(domain.getTotalIva())
                .total(domain.getTotal())
                .build();
    }

    // ──── Helpers ────────────────────────────────────────────────────────────

    private Empresa buildEmpresa(FacturaEntity entity) {
        if (entity.getNitEmpresa() == null) return null;
        return Empresa.builder()
                .nit(entity.getNitEmpresa())
                .razonSocial(entity.getRazonSocialEmpresa())
                .build();
    }

    private Empleado buildEmpleado(FacturaEntity entity) {
        if (entity.getIdentificacionEmpleado() == null) return null;
        return Empleado.builder()
                .identificacion(entity.getIdentificacionEmpleado())
                .nombre(entity.getNombreEmpleado())
                .build();
    }
}
