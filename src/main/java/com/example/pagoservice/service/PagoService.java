package com.example.pagoservice.service;

import com.example.pagoservice.dto.PagoRequest;
import com.example.pagoservice.dto.PagoResponse;
import com.example.pagoservice.model.NotaPago;

import java.util.List;

public interface PagoService {
    List<NotaPago> listar();
    PagoResponse generarPago(PagoRequest request);
    void actualizarEstado(Long id, NotaPago.EstadoPago nuevoEstado);
}
