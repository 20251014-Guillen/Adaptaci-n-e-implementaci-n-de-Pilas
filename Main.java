/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.pilas;

/**
 * Clase principal para probar el funcionamiento de la Pila.
 *
 * @author Juan José
 */
public class Main {

    public static void main(String[] args) {

        Pila<Integer> pila = new Pila<>();

        System.out.println("Estructura de datos pilaa");

        // Comprobar si la pila está vacía
        System.out.println("\n¿La pila está vacía? " + pila.estaVacia());

        // Agregar elementos
        System.out.println("\n--Agregar elementos--");

        pila.push(10);
        pila.push(20);
        pila.push(30);

        System.out.println("Se agregaron: 10, 20 y 30");

        // Consultar el elemento de la cima
        System.out.println("\nConsultar cima");
        System.out.println("Elemento en la cima: " + pila.peek());

        // Mostrar tamaño
        System.out.println("\nMOstrar tamaño");
        System.out.println("Cantidad de elementos: " + pila.obtenerTamanio());

        // Eliminar elementos
        System.out.println("\nEliminar elementos");

        System.out.println("Elemento eliminado: " + pila.pop());
        System.out.println("Elemento eliminado: " + pila.pop());

        // Consultar nuevamente la cima
        System.out.println("\nElemento actual en la cima: " + pila.peek());

        // Mostrar tamaño actualizado
        System.out.println("Tamaño actual: " + pila.obtenerTamanio());

        // Eliminar el último elemento
        System.out.println("\nElemento eliminado: " + pila.pop());

        // Comprobar si está vacía
        System.out.println("\nComprobar pila vacia");
        System.out.println("¿La pila está vacía? " + pila.estaVacia());

        // Comprobar manejo de excepciones
        System.out.println("\nManejo de excepciones");

        try {
            pila.pop();
        } catch (IllegalStateException e) {
            System.out.println("error controlado: " + e.getMessage());
        }

        try {
            pila.peek();
        } catch (IllegalStateException e) {
            System.out.println("error controlado: " + e.getMessage());
        }

        System.out.println("\nAqui terminan mis prubas");
    }
}
