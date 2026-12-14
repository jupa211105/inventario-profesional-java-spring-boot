package com.inventario.inventarioprofesional.repository;

import com.inventario.inventarioprofesional.model.TokenRevocados;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TokenRevocadoRepository extends JpaRepository<TokenRevocados, Long> {

    boolean existsByjti(String jti);
}
