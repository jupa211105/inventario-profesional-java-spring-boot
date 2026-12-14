package com.inventario.inventarioprofesional.model;


import jakarta.persistence.*;

@Entity
@Table(name = "tokenRevocados")
public class TokenRevocados {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "jti", nullable = false)
    private String jti;

    public TokenRevocados(){}

    public TokenRevocados(String jti){
        this.jti = jti;
    }

    public TokenRevocados(Long id, String jti){
        this.id = id;
        this.jti = jti;
    }


    public Long getId(){
        return id;
    }

    public String getJti(){
        return jti;
    }

    public void setId(Long id){
        this.id = id;
    }

    public void setJti(String jti){
        this.jti = jti;
    }

}
