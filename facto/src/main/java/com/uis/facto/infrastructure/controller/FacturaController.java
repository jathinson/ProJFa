package com.uis.facto.infrastructure.controller;

import com.uis.facto.application.usecase.CrearFacturaUseCase;
import com.uis.facto.domain.model.Factura;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Slf4j
@RestController
@RequestMapping("/api/v1/facturas")
@RequiredArgsConstructor
public class FacturaController {

    private final CrearFacturaUseCase crearFacturaUseCase;

    @PostMapping
    public ResponseEntity<Factura> crear(@Valid @RequestBody Factura factura) {
        log.info("POST /api/v1/facturas - Creando nueva factura");
        Factura nueva = crearFacturaUseCase.ejecutar(factura);
        return ResponseEntity.status(HttpStatus.CREATED).body(nueva);
    }

    @GetMapping
    public ResponseEntity<List<Factura>> listarTodas() {
        log.info("GET /api/v1/facturas - Listando todas las facturas");
        return ResponseEntity.ok(crearFacturaUseCase.listarTodas());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Factura> buscarPorId(@PathVariable Long id) {
        log.info("GET /api/v1/facturas/{} - Buscando factura", id);
        return crearFacturaUseCase.buscarPorId(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/cliente/{clienteId}")
    public ResponseEntity<List<Factura>> buscarPorCliente(@PathVariable Long clienteId) {
        log.info("GET /api/v1/facturas/cliente/{} - Buscando facturas por cliente", clienteId);
        return ResponseEntity.ok(crearFacturaUseCase.listarPorCliente(clienteId));
    }

    @PatchMapping("/{id}/anular")
    public ResponseEntity<Factura> anular(@PathVariable Long id) {
        log.info("PATCH /api/v1/facturas/{}/anular - Anulando factura", id);
        try {
            Factura anulada = crearFacturaUseCase.anular(id);
            return ResponseEntity.ok(anulada);
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }
}
