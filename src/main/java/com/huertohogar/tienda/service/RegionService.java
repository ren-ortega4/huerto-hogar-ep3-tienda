package com.huertohogar.tienda.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.huertohogar.tienda.Repository.RegionRepository;
import com.huertohogar.tienda.model.Region;

import jakarta.transaction.Transactional;

@Service
@Transactional
public class RegionService {

    @Autowired
    private RegionRepository regionRepository;

    public List<Region> obtenerRegiones(){
        return regionRepository.findAll();
    }


    public Region guardarRegion(Region region){
        return regionRepository.save(region);
    }


    public void eliminarRegion(Long id){
        regionRepository.deleteById(id);
    }
}
