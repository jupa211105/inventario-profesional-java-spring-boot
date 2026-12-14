package com.inventario.inventarioprofesional.service;

import com.inventario.inventarioprofesional.exception.ErrorOperacionException;
import com.inventario.inventarioprofesional.exception.TokenRevocadoException;
import com.inventario.inventarioprofesional.model.TokenRevocados;
import com.inventario.inventarioprofesional.repository.TokenRevocadoRepository;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.stereotype.Service;

@Service
public class TokenRevocadosService {
    private final TokenRevocadoRepository tokenRevocadoRepository;

    public TokenRevocadosService(TokenRevocadoRepository tokenRevocadoRepository){
        this.tokenRevocadoRepository = tokenRevocadoRepository;
    }


    public void revocarToken(TokenRevocados tokenRevocados){
        try{
            tokenRevocadoRepository.saveAndFlush(tokenRevocados);
        }
        catch (DataIntegrityViolationException e){
            throw new ErrorOperacionException("Error al momento de revocar el token", e);
        }
    }

    public void validarTokenRevocado(TokenRevocados tokenRevocados){
            if(tokenRevocadoRepository.existsByjti(tokenRevocados.getJti())){
                throw new TokenRevocadoException("El token ya ha sido revocado");
            }
    }

}
