package com.huertohogar.tienda.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.huertohogar.tienda.model.Region;

@Repository
public interface RegionRepository extends JpaRepository<Region, Long>{

}
