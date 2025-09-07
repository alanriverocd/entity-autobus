package com.excursion.autobus.controller;

import com.excursion.autobus.model.Autobus;
import com.excursion.autobus.service.AutobusService;
import com.excursion.autobus.model.ApiResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/autobuses")
public class AutobusController {

    @Autowired
    private AutobusService service;

    @GetMapping
    public ResponseEntity<ApiResponse<List<Autobus>>> listar() {
        List<Autobus> lista = service.listar();
        ApiResponse<List<Autobus>> response = new ApiResponse<>(200, "OK", null, lista);
        return ResponseEntity.ok(response);
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<Autobus>> obtener(@PathVariable Long id) {
        Autobus autobus = service.obtener(id);
        if (autobus != null) {
            ApiResponse<Autobus> response = new ApiResponse<>(200, "OK", null, autobus);
            return ResponseEntity.ok(response);
        } else {
            ApiResponse<Autobus> response = new ApiResponse<>(404, "No encontrado", "No existe autobús con ese ID", null);
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(response);
        }
    }

    @PostMapping
    public ResponseEntity<ApiResponse<Autobus>> guardar(@RequestBody Autobus a) {
        service.guardar(a);
        ApiResponse<Autobus> response = new ApiResponse<>(201, "Autobús creado", null, a);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<Autobus>> actualizar(@PathVariable Long id, @RequestBody Autobus a) {
        a.setIdAutobus(id);
        service.actualizar(a);
        ApiResponse<Autobus> response = new ApiResponse<>(200, "Autobús actualizado", null, a);
        return ResponseEntity.ok(response);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<Void>> eliminar(@PathVariable Long id) {
        try {
            Autobus autobus = service.obtener(id);
            if (autobus == null) {
                ApiResponse<Void> response = new ApiResponse<>(404, "No encontrado", "No existe autobús con ese ID", null);
                return ResponseEntity.status(HttpStatus.NOT_FOUND).body(response);
            }
            service.eliminar(id);
            ApiResponse<Void> response = new ApiResponse<>(200, "Autobús eliminado", null, null);
            return ResponseEntity.ok(response);
        } catch (Exception ex) {
            ApiResponse<Void> response = new ApiResponse<>(500, "Error al eliminar", ex.getMessage(), null);
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(response);
        }
    }
}