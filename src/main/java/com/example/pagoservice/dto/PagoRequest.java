package com.example.pagoservice.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class PagoRequest {
    private Long citaId;
    private Long pacienteId;
    private String especialidad;
}
