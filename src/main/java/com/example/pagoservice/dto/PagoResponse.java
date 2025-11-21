package com.example.pagoservice.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public class PagoResponse {
    private String mensaje;
    private Long notaPagoId;
    private Double monto;
}
