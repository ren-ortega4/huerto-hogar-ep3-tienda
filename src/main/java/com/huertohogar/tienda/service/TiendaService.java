package com.huertohogar.tienda.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.huertohogar.tienda.Repository.TiendaRepository;
import com.huertohogar.tienda.Repository.ComunaRepository;
import com.huertohogar.tienda.model.Tienda;
import com.huertohogar.tienda.model.Comuna;

import jakarta.transaction.Transactional;

@Service
@Transactional
public class TiendaService {

    @Autowired
    private TiendaRepository tiendaRepository;

    @Autowired
    private ComunaRepository comunaRepository;

    public List<Tienda> obtenerTiendas(){
        return tiendaRepository.findAll();
    }

    public Tienda guardarTienda(Tienda tienda){
        // Validar que la comuna existe
        if (tienda.getComuna() == null || tienda.getComuna().getId() == null) {
            throw new IllegalArgumentException("La tienda debe tener una comuna válida");
        }
        
        Optional<Comuna> comunaExiste = comunaRepository.findById(tienda.getComuna().getId());
        if (!comunaExiste.isPresent()) {
            throw new IllegalArgumentException("La comuna con ID " + tienda.getComuna().getId() + " no existe");
        }
        
        // Establecer la comuna completa en la tienda
        tienda.setComuna(comunaExiste.get());
        
        return tiendaRepository.save(tienda);
    }

    public Tienda obtenerTiendaPorId(Long id){
        return tiendaRepository.findById(id).orElse(null);
    }

    public void eliminarTienda(Long id){
        tiendaRepository.deleteById(id);
    }
}
