package com.huertohogar.tienda.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.ErrorResponse;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.huertohogar.tienda.model.Comuna;
import com.huertohogar.tienda.service.ComunaService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.ExampleObject;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;

@RestController
@RequestMapping("/api/v1/comuna")
public class ComunaController {

    @Autowired
    private ComunaService comunaService;

    @GetMapping
    @Operation(summary = "Obtener la lista de comunas", description = "Devuelve una lista de todas las comunas disponibles en el sistema.")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Lista de comunas obtenida exitosamente",
                    content = @Content(mediaType = "application/json", schema = @Schema(implementation = Comuna.class),
                    examples = @ExampleObject(value = "[{\"id\":1,\"nombre\":\"Comuna A\"},{\"id\":2,\"nombre\":\"Comuna B\"}]"))),
        @ApiResponse(responseCode = "500", description = "Error interno del servidor", content = @Content(mediaType = "application/json", schema = @Schema(implementation = ErrorResponse.class)))
    })
    public ResponseEntity<List<Comuna>> listarComunas(){
        try {
            List<Comuna> comunas = comunaService.obtenerComunas();
            return ResponseEntity.ok(comunas);
        } catch (Exception e) {
            return ResponseEntity.status(500).build();
        }
    }

    @PostMapping("/añadirComuna")
    @Operation(summary = "Crear Comuna", description = "Crea una nueva comuna con la información proporcionada.")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "201", description = "Comuna creada exitosamente",
                    content = @Content(mediaType = "application/json", schema = @Schema(implementation = Comuna.class),
                    examples = @ExampleObject(value = "{\"id\":3,\"nombre\":\"Comuna C\"}"))),
        @ApiResponse(responseCode = "400", description = "Solicitud incorrecta", content = @Content(mediaType = "application/json", schema = @Schema(implementation = ErrorResponse.class)))
    })
    public ResponseEntity<Comuna> crearComuna(@RequestBody Comuna comuna){
        try {
            Comuna comunaCreada = comunaService.guardarComuna(comuna);
            return ResponseEntity.status(201).body(comunaCreada);
        } catch (Exception e) {
            return ResponseEntity.status(500).build();
        }
    }

    @DeleteMapping("/eliminar/{id}")
    @Operation(summary = "Eliminar Comuna", description = "Elimina una comuna por su ID.")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Comuna eliminada exitosamente", content = @Content),
        @ApiResponse(responseCode = "404", description = "Comuna no encontrada", content = @Content(mediaType = "application/json", schema = @Schema(implementation = ErrorResponse.class)))
    })
    public ResponseEntity<Void> eliminarComuna(@PathVariable Long id){
        try {
            comunaService.eliminarComuna(id);
            return ResponseEntity.noContent().build();
        } catch (Exception e) {
            return ResponseEntity.notFound().build();
        }
    }

}
