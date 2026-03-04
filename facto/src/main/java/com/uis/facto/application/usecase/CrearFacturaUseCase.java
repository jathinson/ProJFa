package com.uis.facto.application.usecase;

import com.uis.facto.domain.model.Factura;
import com.uis.facto.domain.repository.FacturaRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.Optional;

@Slf4j
@Service
@RequiredArgsConstructor
public class CrearFacturaUseCase {

    private final FacturaRepository facturaRepository;

    public Factura ejecutar(Factura factura) {
        log.info("Creando factura para cliente: {}", factura.getCliente().getId());

        validarFactura(factura);

        factura.setNumero(generarNumeroFactura());
        factura.setFechaEmision(LocalDateTime.now());
        factura.setEstado("ACTIVA");

        if (factura.getFechaVencimiento() == null) {
            factura.setFechaVencimiento(LocalDateTime.now().plusDays(30));
        }

        factura.calcularTotales();

        Factura facturaGuardada = facturaRepository.guardar(factura);
        log.info("Factura creada con número: {}", facturaGuardada.getNumero());

        return facturaGuardada;
    }

    public Optional<Factura> buscarPorId(Long id) {
        return facturaRepository.buscarPorId(id);
    }

    public List<Factura> listarTodas() {
        return facturaRepository.buscarTodas();
    }

    public List<Factura> listarPorCliente(Long clienteId) {
        return facturaRepository.buscarPorClienteId(clienteId);
    }

    public Factura anular(Long id) {
        Factura factura = facturaRepository.buscarPorId(id)
                .orElseThrow(() -> new RuntimeException("Factura no encontrada con ID: " + id));
        factura.setEstado("ANULADA");
        return facturaRepository.guardar(factura);
    }

    private void validarFactura(Factura factura) {
        if (factura.getCliente() == null) {
            throw new IllegalArgumentException("La factura debe tener un cliente asociado");
        }
        if (factura.getDetalles() == null || factura.getDetalles().isEmpty()) {
            throw new IllegalArgumentException("La factura debe tener al menos un detalle");
        }
        factura.getDetalles().forEach(detalle -> {
            if (detalle.getCantidad() <= 0) {
                throw new IllegalArgumentException("La cantidad del detalle debe ser mayor a cero");
            }
            if (detalle.getPrecioUnitario() == null || detalle.getPrecioUnitario().signum() <= 0) {
                throw new IllegalArgumentException("El precio unitario del detalle debe ser mayor a cero");
            }
        });
    }

    private String generarNumeroFactura() {
        String prefijo = "FACT-";
        String timestamp = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyyMMddHHmmss"));
        return prefijo + timestamp;
    }
}
