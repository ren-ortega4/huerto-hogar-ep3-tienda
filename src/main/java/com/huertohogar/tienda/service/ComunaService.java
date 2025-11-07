package com.huertohogar.tienda.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.huertohogar.tienda.Repository.ComunaRepository;
import com.huertohogar.tienda.Repository.RegionRepository;
import com.huertohogar.tienda.model.Comuna;
import com.huertohogar.tienda.model.Region;

import jakarta.transaction.Transactional;

@Service
@Transactional
public class ComunaService {

    @Autowired
    private ComunaRepository comunaRepository;

    @Autowired
    private RegionRepository regionRepository;

    public List<Comuna> obtenerComunas(){
        return comunaRepository.findAll();
    }

    public Comuna guardarComuna(Comuna comuna){
        // Validar que la región existe
        if (comuna.getRegion() == null || comuna.getRegion().getId() == null) {
            throw new IllegalArgumentException("La comuna debe tener una región válida");
        }
        
        Optional<Region> regionExiste = regionRepository.findById(comuna.getRegion().getId());
        if (!regionExiste.isPresent()) {
            throw new IllegalArgumentException("La región con ID " + comuna.getRegion().getId() + " no existe");
        }
        
        // Establecer la región completa en la comuna
        comuna.setRegion(regionExiste.get());
        
        return comunaRepository.save(comuna);
    }

    public void eliminarComuna(Long id){
        comunaRepository.deleteById(id);
    }

}
