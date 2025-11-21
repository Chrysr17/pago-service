package com.example.pagoservice.service.impl;

import com.example.pagoservice.dto.PagoRequest;
import com.example.pagoservice.dto.PagoResponse;
import com.example.pagoservice.model.CitaRef;
import com.example.pagoservice.model.Especialidad;
import com.example.pagoservice.model.NotaPago;
import com.example.pagoservice.repository.EspecialidadRepository;
import com.example.pagoservice.repository.NotaPagoRepository;
import com.example.pagoservice.service.PagoService;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class PagoServiceImpl implements PagoService {

    private final NotaPagoRepository pagoRepository;
    private final EspecialidadRepository especialidadRepository;

    public PagoServiceImpl(NotaPagoRepository pagoRepository, EspecialidadRepository especialidadRepository) {
        this.pagoRepository = pagoRepository;
        this.especialidadRepository = especialidadRepository;
    }

    @Override
    public List<NotaPago> listar() {
        return pagoRepository.findAll();
    }

    @Override
    public PagoResponse generarPago(PagoRequest request) {
        Especialidad especialidad = especialidadRepository.findByNombre(request.getEspecialidad())
                .orElseThrow(() -> new RuntimeException("Especialidad no encontrada"));
        CitaRef citaRef = CitaRef.builder()
                .citaId(request.getCitaId())
                .pacienteId(request.getPacienteId())
                .especialidad(request.getEspecialidad())
                .build();

        NotaPago notaPago = NotaPago.builder()
                .citaRef(citaRef)
                .monto(especialidad.getPrecio())
                .estado(NotaPago.EstadoPago.PENDIENTE)
                .fechaEmision(LocalDateTime.now())
                .build();
        pagoRepository.save(notaPago);

        return new PagoResponse("Pago generado correctamente", notaPago.getId(), notaPago.getMonto());
    }

    @Override
    public void actualizarEstado(Long id, NotaPago.EstadoPago nuevoEstado) {

        NotaPago notaPago = pagoRepository.findById(id)
                .orElseThrow(()-> new RuntimeException("Nota de pago no encontrada"));
                notaPago.setEstado(nuevoEstado);
                pagoRepository.save(notaPago);
    }
}
