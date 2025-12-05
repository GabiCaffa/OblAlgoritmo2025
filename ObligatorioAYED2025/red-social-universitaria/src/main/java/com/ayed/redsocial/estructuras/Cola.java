package com.ayed.redsocial.estructuras;

public class Cola<T> {

    private class Nodo {
        T dato;
        Nodo siguiente;

        Nodo(T dato) {
            this.dato = dato;
            this.siguiente = null;
        }
    }

    private Nodo frente;
    private Nodo fin;
    private int tamanio;

    public Cola() {
        this.frente = null;
        this.fin = null;
        this.tamanio = 0;
    }

    // Encolar (agregar al final)
    public void encolar(T dato) {
        Nodo nuevoNodo = new Nodo(dato);

        if (estaVacia()) {
            frente = nuevoNodo;
            fin = nuevoNodo;
        } else {
            fin.siguiente = nuevoNodo;
            fin = nuevoNodo;
        }
        tamanio++;
    }

    // Desencolar (remover del frente)
    public T desencolar() {
        if (estaVacia()) {
            throw new IllegalStateException("La cola está vacía");
        }

        T dato = frente.dato;
        frente = frente.siguiente;

        if (frente == null) {
            fin = null;
        }

        tamanio--;
        return dato;
    }

    // Ver el frente sin remover
    public T verFrente() {
        if (estaVacia()) {
            throw new IllegalStateException("La cola está vacía");
        }
        return frente.dato;
    }

    // Verificar si está vacía
    public boolean estaVacia() {
        return frente == null;
    }

    // Obtener tamaño
    public int tamanio() {
        return tamanio;
    }

    // Convertir a array para iterar
    public T[] aArray() {
        @SuppressWarnings("unchecked")
        T[] array = (T[]) new Object[tamanio];
        Nodo actual = frente;
        int i = 0;
        while (actual != null) {
            array[i++] = actual.dato;
            actual = actual.siguiente;
        }
        return array;
    }

    // Limpiar la cola
    public void limpiar() {
        frente = null;
        fin = null;
        tamanio = 0;
    }
}