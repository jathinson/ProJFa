package com.uis.facto.infrastructure.persistence.adapter;

import com.uis.facto.domain.model.Factura;
import com.uis.facto.domain.repository.FacturaRepository;
import com.uis.facto.infrastructure.mapper.FacturaMapper;
import com.uis.facto.infrastructure.persistence.entity.FacturaEntity;
import com.uis.facto.infrastructure.persistence.repository.JpaFacturaRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;

@Component
@RequiredArgsConstructor
public class FacturaRepositoryAdapter implements FacturaRepository {

    private final JpaFacturaRepository jpaFacturaRepository;
    private final FacturaMapper facturaMapper;

    @Override
    public Factura guardar(Factura factura) {
        FacturaEntity entity = facturaMapper.toEntity(factura);
        FacturaEntity saved = jpaFacturaRepository.save(entity);
        return facturaMapper.toDomain(saved);
    }

    @Override
    public Optional<Factura> buscarPorId(Long id) {
        return jpaFacturaRepository.findByIdWithCliente(id)
                .map(facturaMapper::toDomain);
    }

    @Override
    public Optional<Factura> buscarPorNumero(String numero) {
        return jpaFacturaRepository.findByNumero(numero)
                .map(facturaMapper::toDomain);
    }

    @Override
    public List<Factura> buscarTodas() {
        return facturaMapper.toDomainList(jpaFacturaRepository.findAll());
    }

    @Override
    public List<Factura> buscarPorClienteId(Long clienteId) {
        return facturaMapper.toDomainList(jpaFacturaRepository.findByClienteId(clienteId));
    }

    @Override
    public List<Factura> buscarPorEstado(String estado) {
        return facturaMapper.toDomainList(jpaFacturaRepository.findByEstado(estado));
    }

    @Override
    public void eliminar(Long id) {
        jpaFacturaRepository.deleteById(id);
    }

    @Override
    public boolean existePorNumero(String numero) {
        return jpaFacturaRepository.existsByNumero(numero);
    }
}
