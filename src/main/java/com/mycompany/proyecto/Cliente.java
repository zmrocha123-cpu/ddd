/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.proyecto;

/**
 *
 * @author ANGEL ROCHA
 */
public class Cliente {
    private String nombre;
    private String telefono;
    private int ventas;

    public Cliente(String n,String t) {
        nombre=n;
        telefono=t;
        ventas=0;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getTelefono() {
        return telefono;
    }

    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }
    public void incrementarV() {
        ventas=ventas+1;
    }

    public void mostrar() {
        System.out.println("Cliente: "+nombre);
        System.out.println("Telefono: "+telefono);
    }
}


