package com.huertohogar.tienda.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.huertohogar.tienda.model.Tienda;

@Repository
public interface TiendaRepository extends JpaRepository<Tienda, Long>{

}
