package com.ejemplo.demo.api.controller;

import com.ejemplo.demo.api.DemoEstadoApi; 
import com.ejemplo.demo.api.dto.EstadoResponse; 
import com.ejemplo.demo.domain.service.EstadoSingletonService;
import com.ejemplo.demo.util.EstadoManual;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class EstadoComparacionController implements DemoEstadoApi {

    private final EstadoSingletonService estadoSingletonService;

    public EstadoComparacionController(EstadoSingletonService estadoSingletonService) {
        this.estadoSingletonService = estadoSingletonService;
    }

    @Override
    public ResponseEntity<EstadoResponse> actualizarSingleton(String valor) {

        int nuevoValor = Integer.parseInt(valor);
        int actual = estadoSingletonService.actualizar(nuevoValor);
        
        return ResponseEntity.ok(new EstadoResponse("singleton", String.valueOf(actual)));
    }

    @Override
    public ResponseEntity<EstadoResponse> obtenerSingleton() {
        int actual = estadoSingletonService.obtenerActual();
        return ResponseEntity.ok(new EstadoResponse("singleton", String.valueOf(actual)));
    }

    @Override
    public ResponseEntity<EstadoResponse> reiniciarSingleton() {
        int actual = estadoSingletonService.reiniciar();
        return ResponseEntity.ok(new EstadoResponse("singleton", String.valueOf(actual)));
    }

    @Override
    public ResponseEntity<EstadoResponse> actualizarManual(String valor) {
        EstadoManual estadoManual = new EstadoManual();
        estadoManual.setValor(Integer.parseInt(valor));
        return ResponseEntity.ok(new EstadoResponse("manual", String.valueOf(estadoManual.getValor())));
    }

    @Override
    public ResponseEntity<EstadoResponse> obtenerManual() {
        EstadoManual estadoManual = new EstadoManual();
        return ResponseEntity.ok(new EstadoResponse("manual", String.valueOf(estadoManual.getValor())));
    }
}