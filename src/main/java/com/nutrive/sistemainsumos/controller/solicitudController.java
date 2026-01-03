package com.nutrive.sistemainsumos.controller;

import com.nutrive.sistemainsumos.model.solicitudModel;
import com.nutrive.sistemainsumos.repository.solicitudRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/solicitudes")
public class solicitudController {

    @Autowired
    private solicitudRepository solicitudRepository;

    // Obtener todas las solicitudes
    @GetMapping
    public List<solicitudModel> listarSolicitudes() {
        return solicitudRepository.findAll();
    }

    // Obtener solicitud por ID
    @GetMapping("/{id}")
    public ResponseEntity<solicitudModel> obtenerPorId(@PathVariable Long id) {
        return solicitudRepository.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // Guardar una nueva solicitud
    @PostMapping
    public solicitudModel guardarSolicitud(@RequestBody solicitudModel solicitud) {
        return solicitudRepository.save(solicitud);
    }

   // Actualizar solicitud
    @RestController
@RequestMapping("/solicitudes")
public class SolicitudController {

    @PutMapping("/{id}")
    public ResponseEntity<solicitudModel> actualizarSolicitud(
            @PathVariable Long id,
            @RequestBody solicitudModel solicitud) {

        return solicitudRepository.findById(id).map(s -> {
            s.setDescripcion(solicitud.getDescripcion());
            s.setEstado(solicitud.getEstado());
            return ResponseEntity.ok(solicitudRepository.save(s));
        }).orElse(ResponseEntity.notFound().build());
    }
}


 // Eliminar solicitud
@DeleteMapping("/{id}")
public String eliminarSolicitud(@PathVariable Long id) {
    try {
        solicitudModel solicitudExistente = solicitudRepository.findById(id).orElse(null);

        if (solicitudExistente != null) {
            solicitudRepository.deleteById(id);
            return "Solicitud eliminada correctamente";
        } else {
            return "Solicitud no encontrada";
        }

    } catch (Exception e) {
        return "Error al eliminar la solicitud: " + e.getMessage();
    }
}
}