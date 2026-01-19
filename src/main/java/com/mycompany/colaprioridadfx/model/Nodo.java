/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.colaprioridadfx.model;

/**
 *
 * @author User
 */
public class Nodo {
    public String dato;
    public Nodo siguiente;
    public int prioridad;

    public Nodo(String dato, int prioridad) {
        this.dato = dato;
        this.prioridad = prioridad;
    }  
}
