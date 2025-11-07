package com.huertohogar.tienda.DTO;

import java.util.Set;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class TiendaDTO {
    private Long id;
    private String nombre;
    private String direccion;
    private String telefono;
    private Set<ComunaDTO> comuna;
}
