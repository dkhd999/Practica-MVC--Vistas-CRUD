/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.practica.modelo;

/**
 *
 * @author hp
 */
public class Main {
    public static void main(String[] args) {
        
        //OBJETO PAIS
        Pais p=new Pais();
        p.setNombre("Ecuador");
        p.setCapital("Quito");
        
        //OBJETO O INSTANCIA DE DIRECCION
        Direccion d=new Direccion();
        d.setCalle("Bolívar");
        d.setCiudad("Ibarra");
        d.setCodigoPostal(100100);
        d.setPais(p);
        System.out.println(d.toString());
        
        
        
        
    }
    
}
