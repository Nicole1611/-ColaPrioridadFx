/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.colaprioridadfx.model;


/**
 *
 * @author SO_LAB1_PC07
 */
public class Cola {
    private Nodo frente;
    private Nodo ultimo;
    
   public boolean encolar(String dato, int prioridad) {
        Nodo nuevo = new Nodo(dato, prioridad);
        if (frente == null) {
            frente = nuevo;
            ultimo = nuevo;
            return true;
        }
        if (prioridad < frente.prioridad) {
            nuevo.siguiente = frente;
            frente = nuevo;
            return true;
        }
        Nodo actual = frente;
        while (actual.siguiente != null &&
               prioridad >= actual.siguiente.prioridad) {
            actual = actual.siguiente;
        }

        nuevo.siguiente = actual.siguiente;
        actual.siguiente = nuevo;
        if (nuevo.siguiente == null) {
            ultimo = nuevo;
        }

        return true;
    }
    public String desencolar(){
        if(isEmpty()){
            return "Cola Vacia";
        }
        else{
            String datoe = frente.dato; 
            frente=frente.siguiente;
            return "Valor eliminado: "+datoe;
        }
    }
    public boolean isEmpty(){
        boolean res;
        if(frente==null){
            res = true;
            return res;
        }
        else{
            res=false;
        }
        return res;
    }
    public String peek(){
        return frente.dato;
    }
    public boolean isfull(){
        return true;
    }
    public void mostrar(){
        if (isEmpty()) {
        System.out.println("Cola vacía");
    } else {
        Nodo actual = frente; 
        while (actual != null) { 
            System.out.println("Letra: " + actual.dato + " Prioridad:" + actual.prioridad);
            actual = actual.siguiente; 
        }
    }    
        
    }

    public Nodo getFrente() {
        return frente;
    }

    public Nodo getUltimo() {
        return ultimo;
    }
    
    public void mostrarDatos(){
        encolar("a", 3);
        encolar("b", 2);
        encolar("c", 5);
        encolar("d", 4);
        System.out.println("Letras Ingresadas");
        mostrar();
        System.out.println(desencolar());
        System.out.println(desencolar());
        System.out.println("La cola esta vacia? "+isEmpty());
        System.out.println("Ultimo numero de la cola: "+ peek());   
        System.out.println("Letras Ingresadas");
        mostrar();
    }
    
}

    

