package com.ejemplo.demo.api.controller;

import com.ejemplo.demo.api.WorkshopApi;
import com.ejemplo.demo.api.dto.SaludoRequest;
import com.ejemplo.demo.api.dto.SaludoResponse;
import com.ejemplo.demo.api.dto.WorkshopStatus;
import com.ejemplo.demo.domain.service.SaludoService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class SaludoController implements WorkshopApi {

    private final SaludoService saludoService;

    public SaludoController(SaludoService saludoService) {
        this.saludoService = saludoService;
    }

    @Override
    public ResponseEntity<WorkshopStatus> getWorkshopHealth() {

        WorkshopStatus status = new WorkshopStatus("ok", "Workshop Spring Boot activo");
        return ResponseEntity.ok(status);
    }

    @Override
    public ResponseEntity<SaludoResponse> saludarPorGet(String nombre) {
        return ResponseEntity.ok(saludoService.crearSaludo(nombre));
    }

    @Override
    public ResponseEntity<SaludoResponse> saludarPorPost(SaludoRequest saludoRequest) {

        return ResponseEntity.ok(saludoService.crearSaludo(saludoRequest.nombre()));
    }
}