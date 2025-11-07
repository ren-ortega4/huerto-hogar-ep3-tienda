package com.huertohogar.tienda.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.huertohogar.tienda.model.Region;
import com.huertohogar.tienda.service.RegionService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.ExampleObject;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;

import org.springframework.web.ErrorResponse;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;


@RestController
@RequestMapping("/api/v1/region")
public class RegionController {

    @Autowired
    private RegionService regionService;

    @GetMapping
    @Operation(summary = "Listar Regiones", description = "Obtiene una lista de todas las regiones disponibles.")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Lista de regiones obtenida exitosamente",
                    content = @Content(mediaType = "application/json", schema = @Schema(implementation = Region.class),
                    examples = @ExampleObject(value = "[{\"id\":1,\"nombre\":\"Región A\"},{\"id\":2,\"nombre\":\"Región B\"}]"))),
        @ApiResponse(responseCode = "500", description = "Error interno del servidor", content = @Content(mediaType = "application/json", schema = @Schema(implementation = ErrorResponse.class)))
    })
    public ResponseEntity<List<Region>> listarRegiones(){
        try {
            List<Region> regiones = regionService.obtenerRegiones();
            return ResponseEntity.ok(regiones);
        } catch (Exception e) {
            return ResponseEntity.status(500).build();
        }
    }

    @PostMapping("/añadirRegion")
    @Operation(summary = "Crear Región", description = "Crea una nueva región con la información proporcionada.")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "201", description = "Región creada exitosamente",
                    content = @Content(mediaType = "application/json", schema = @Schema(implementation = Region.class),
                    examples = @ExampleObject(value = "{\"id\":3,\"nombre\":\"Región C\"}"))),
        @ApiResponse(responseCode = "400", description = "Solicitud incorrecta", content = @Content(mediaType = "application/json", schema = @Schema(implementation = ErrorResponse.class)))
    })
    public ResponseEntity <Region> crearRegion(@RequestBody Region region){
        try {
            Region regionCreada = regionService.guardarRegion(region);
            return ResponseEntity.status(201).body(regionCreada);
        } catch (Exception e) {
            return ResponseEntity.status(500).build();
        }
    }

    @DeleteMapping("/eliminar/{id}")
    @Operation(summary = "Eliminar Región", description = "Elimina una región por su ID.")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Región eliminada exitosamente", content = @Content),
        @ApiResponse(responseCode = "404", description = "Región no encontrada", content = @Content(mediaType = "application/json", schema = @Schema(implementation = ErrorResponse.class)))
    })
    public ResponseEntity<Void> eliminarRegion(@PathVariable Long id){
        try {
            regionService.eliminarRegion(id);
            return ResponseEntity.noContent().build();
        } catch (Exception e) {
            return ResponseEntity.notFound().build();
        }
    }
    
}
