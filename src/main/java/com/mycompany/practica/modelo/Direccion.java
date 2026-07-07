/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.practica.modelo;

/**
 *
 * @author hp
 */
public class Direccion {
    private String calle;
    private String ciudad;
    private int codigoPostal;
    private Pais pais;

    public Direccion() {
    }

    public Direccion(String calle, String ciudad, int codigoPostal, Pais pais) {
        this.calle = calle;
        this.ciudad = ciudad;
        this.codigoPostal = codigoPostal;
        this.pais = pais;
    }

    public String getCalle() {
        return calle;
    }

    public void setCalle(String calle) {
        this.calle = calle;
    }

    public String getCiudad() {
        return ciudad;
    }

    public void setCiudad(String ciudad) {
        this.ciudad = ciudad;
    }

    public int getCodigoPostal() {
        return codigoPostal;
    }

    public void setCodigoPostal(int codigoPostal) {
        this.codigoPostal = codigoPostal;
    }

    public Pais getPais() {
        return pais;
    }

    public void setPais(Pais pais) {
        this.pais = pais;
    }

    @Override
    public String toString() {
        return  "Calle:" + calle +"\n"+ 
                "Ciudad:" + ciudad +"\n"+  
                "Código Postal:" + codigoPostal +"\n"+ 
                "País:" + pais.getNombre();
    }
    
    
}
