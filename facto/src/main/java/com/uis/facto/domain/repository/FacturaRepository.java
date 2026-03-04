package com.uis.facto.domain.repository;

import com.uis.facto.domain.model.Factura;

import java.util.List;
import java.util.Optional;

public interface FacturaRepository {

    Factura guardar(Factura factura);

    Optional<Factura> buscarPorId(Long id);

    Optional<Factura> buscarPorNumero(String numero);

    List<Factura> buscarTodas();

    List<Factura> buscarPorClienteId(Long clienteId);

    List<Factura> buscarPorEstado(String estado);

    void eliminar(Long id);

    boolean existePorNumero(String numero);
}
