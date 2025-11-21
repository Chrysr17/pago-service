package com.example.pagoservice.controller;

import com.example.pagoservice.dto.PagoRequest;
import com.example.pagoservice.dto.PagoResponse;
import com.example.pagoservice.model.NotaPago;
import com.example.pagoservice.service.PagoService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/pagos")
public class PagoController {

    private final PagoService pagoService;

    public PagoController(PagoService pagoService) {
        this.pagoService = pagoService;
    }

    @GetMapping
    public ResponseEntity<List<NotaPago>> listar(){
        List<NotaPago> pagos = pagoService.listar();
        return ResponseEntity.ok(pagos);
    }

    @PostMapping("/generar")
    public ResponseEntity<PagoResponse> generar(@RequestBody PagoRequest request) {
        PagoResponse pagoResponse = pagoService.generarPago(request);
        return ResponseEntity.ok(pagoResponse);
    }

    @PutMapping("/{id}/estado")
    public ResponseEntity<Void> actualizarEstado(@PathVariable Long id, @RequestParam NotaPago.EstadoPago estadoPago){
        pagoService.actualizarEstado(id, estadoPago);
        return ResponseEntity.noContent().build();
    }

}
