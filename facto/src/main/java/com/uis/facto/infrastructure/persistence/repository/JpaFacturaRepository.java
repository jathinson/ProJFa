package com.uis.facto.infrastructure.persistence.repository;

import com.uis.facto.infrastructure.persistence.entity.FacturaEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface JpaFacturaRepository extends JpaRepository<FacturaEntity, Long> {

    Optional<FacturaEntity> findByNumero(String numero);

    List<FacturaEntity> findByClienteId(Long clienteId);

    List<FacturaEntity> findByEstado(String estado);

    boolean existsByNumero(String numero);

    @Query("SELECT f FROM FacturaEntity f JOIN FETCH f.cliente WHERE f.id = :id")
    Optional<FacturaEntity> findByIdWithCliente(@Param("id") Long id);
}
