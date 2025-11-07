package com.huertohogar.tienda.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.ErrorResponse;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.huertohogar.tienda.model.Tienda;
import com.huertohogar.tienda.service.TiendaService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.ExampleObject;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;


@RestController
@RequestMapping("/api/v1/tienda")
@Tag(name = "Tienda Controller", description = "Operaciones relacionadas con las tiendas")
public class TiendaController {

    @Autowired
    private TiendaService tiendaService;

    @GetMapping
    @Operation(summary = "Listar Tiendas", description = "Obtiene una lista de todas las tiendas disponibles.")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Lista de tiendas obtenida exitosamente", 
                    content = @Content(mediaType = "application/json", schema = @Schema(implementation = Tienda.class),
                    examples = @ExampleObject(value = "[{\"id\":1,\"nombre\":\"Tienda A\",\"direccion\":\"Calle 123\"},{\"id\":2,\"nombre\":\"Tienda B\",\"direccion\":\"Avenida 456\"}]"))),
        @ApiResponse(responseCode = "500", description = "Error interno del servidor", content = @Content(mediaType = "application/json", schema = @Schema(implementation = ErrorResponse.class)))
    })
    public ResponseEntity<List<Tienda>> listarTiendas(){
        try {
            List<Tienda> tiendas = tiendaService.obtenerTiendas();
            return ResponseEntity.ok(tiendas);
        } catch (Exception e) {
            return ResponseEntity.status(500).build();
        }
    }

    @PostMapping("/añadirTienda")
    @Operation(summary = "Crear Tienda", description = "Crea una nueva tienda con la información proporcionada.")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "201", description = "Tienda creada exitosamente",
                    content = @Content(mediaType = "application/json", schema = @Schema(implementation = Tienda.class),
                    examples = @ExampleObject(value = "{\"id\":3,\"nombre\":\"Tienda C\",\"direccion\":\"Boulevard 789\"}"))),
        @ApiResponse(responseCode = "400", description = "Solicitud incorrecta", content = @Content(mediaType = "application/json", schema = @Schema(implementation = ErrorResponse.class)))
    })
    public ResponseEntity<Tienda> crearTienda(@RequestBody Tienda tienda){
        try {
            Tienda tiendaCreada = tiendaService.guardarTienda(tienda);
            return ResponseEntity.status(201).body(tiendaCreada);
        } catch (Exception e) {
            return ResponseEntity.status(500).build();
        }
    }
    
    @DeleteMapping("/eliminar/{id}")
    @Operation(summary = "Eliminar Tienda", description = "Elimina una tienda por su ID.")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Tienda eliminada exitosamente", content = @Content(mediaType = "application/json")),
        @ApiResponse(responseCode = "404", description = "Tienda no encontrada", content = @Content(mediaType = "application/json", schema = @Schema(implementation = ErrorResponse.class)))
    })
    public ResponseEntity<Void> eliminarTienda(@PathVariable Long id){
        try {
            tiendaService.eliminarTienda(id);
        return ResponseEntity.noContent().build();
        } catch (Exception e) {
            return ResponseEntity.notFound().build();
        }
    }

    @GetMapping("/{id}")
    @Operation(summary = "Obtener Tienda por ID", description = "Obtiene los detalles de una tienda específica utilizando su ID.")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Tienda obtenida exitosamente",
                    content = @Content(mediaType = "application/json", schema = @Schema(implementation = Tienda.class),
                    examples = @ExampleObject(value = "{\"id\":1,\"nombre\":\"Tienda A\",\"direccion\":\"Calle 123\"}"))),
        @ApiResponse(responseCode = "404", description = "Tienda no encontrada", content = @Content(mediaType = "application/json", schema = @Schema(implementation = ErrorResponse.class)))
    })
    public ResponseEntity<Tienda> obtenerTiendaPorId(@PathVariable Long id){
        try {
            Tienda tienda = tiendaService.obtenerTiendaPorId(id);
            return ResponseEntity.ok(tienda);
        } catch (Exception e) {
            return ResponseEntity.notFound().build();
        }
    }

}
