package com.example.pagoservice.repository;

import com.example.pagoservice.model.NotaPago;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface NotaPagoRepository extends JpaRepository<NotaPago, Long> {
    List<NotaPago> findByCitaRefPacienteId(Long pacienteId);
}
