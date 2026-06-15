/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.proyecto;

import java.io.Serializable; // Importamos Serializable

/**
 *
 * @author ANGEL ROCHA
 */
public class Cliente implements Serializable { // Implementamos Serializable
    private static final long serialVersionUID = 1L;

    private String nombre;
    private String telefono;

    public Cliente(String n, String t) {
        nombre = n;
        telefono = t;
    }

    // Getters y Setters requeridos para la reconstrucción del flujo de objetos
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

    public void mostrar() {
        System.out.println("Cliente: " + nombre);
        System.out.println("Telefono: " + telefono);
    }
}