package com.huertohogar.tienda.DTO;

import java.util.Set;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ComunaDTO {
    private Long id;
    private String nombre;
    private Set<RegionDTO> region;
}
