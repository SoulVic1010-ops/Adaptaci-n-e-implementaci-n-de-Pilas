/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.uthh.edd.unidad3.pilas;

/**
 * 
 * @author Victo
 */
public class Pila<T> {

    private Nodo<T> tope;
    private int tamanio;

    public Pila() {
        this.tope = null;
        this.tamanio = 0;
    }

    public boolean estaVacia() {
        return tope == null;
    }

    public int getTamanio() {
        return tamanio;
    }

    public Nodo<T> getTope() {
        return tope;
    }

    public void push(T valor) {
        Nodo<T> nuevo = new Nodo<>(valor);
        nuevo.setSiguiente(tope);
        tope = nuevo;
        tamanio++;
    }

    public T pop() {
        if (estaVacia()) {
            throw new IllegalStateException("La pila esta vacia, no se puede hacer pop");
        }
        T valor = tope.getDato();
        tope = tope.getSiguiente();
        tamanio--;
        return valor;
    }

    public T peek() {
        if (estaVacia()) {
            throw new IllegalStateException("La pila esta vacia, no hay cima");
        }
        return tope.getDato();
    }

    public void vaciar() {
        tope = null;
        tamanio = 0;
    }

    public void mostrar() {
        if (estaVacia()) {
            System.out.println("    (pila vacia)");
            return;
        }
        Nodo<T> actual = tope;
        System.out.print("    Cima -> ");
        while (actual != null) {
            System.out.print("[" + actual.getDato() + "]");
            if (actual.getSiguiente() != null) {
                System.out.print(" -> ");
            }
            actual = actual.getSiguiente();
        }
        System.out.println(" <- Fondo");
    }
}
