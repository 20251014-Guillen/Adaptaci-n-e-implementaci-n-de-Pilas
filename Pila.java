/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.pilas;

/**
 * Clase que implementa una estructura de datos Pila utilizando nodos enlazados.
 *
 * @author Juan José
 */
public class Pila<T> {

    private NodoPila<T> tope;
    private int tamano;

    public Pila() {
        this.tope = null;
        this.tamano = 0;
    }

    /**
     * Agrega un elemento en la cima de la pila.
     *
     * @param dato elemento que se agregará.
     */
    public void push(T dato) {
        NodoPila<T> nuevo = new NodoPila<>(dato);
        nuevo.setSiguiente(tope);
        tope = nuevo;
        tamano++;
    }

    /**
     * Retira y devuelve el elemento que se encuentra en la cima.
 
     */
    public T pop() {
        if (estaVacia()) {
            throw new IllegalStateException("La pila está vacía");
        }

        T dato = tope.getDato();
        tope = tope.getSiguiente();
        tamano--;

        return dato;
    }

    /**
     * Consulta el elemento de la cima sin eliminarlo.
  
     */
    public T peek() {
        if (estaVacia()) {
            throw new IllegalStateException("La pila está vacía");
        }

        return tope.getDato();
    }

    /**
     * Comprueba si la pila no contiene elementos.
     */
    public boolean estaVacia() {
        return tope == null;
    }

    public int obtenerTamanio() {
        return tamano;
    }

}
