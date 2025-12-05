package com.ayed.redsocial.estructuras;

public class Grafo {
    
    private int[][] matrizAdyacencia;
    private int numeroVertices;
    private int capacidad;
    
    public Grafo(int capacidadInicial) {
        this.capacidad = capacidadInicial;
        this.numeroVertices = 0;
        this.matrizAdyacencia = new int[capacidad][capacidad];
    }
    
    // Agregar un vértice (usuario)
    public int agregarVertice() {
        if (numeroVertices >= capacidad) {
            expandirCapacidad();
        }
        return numeroVertices++;
    }
    
    // Expandir la capacidad del grafo si es necesario
    private void expandirCapacidad() {
        int nuevaCapacidad = capacidad * 2;
        int[][] nuevaMatriz = new int[nuevaCapacidad][nuevaCapacidad];
        
        for (int i = 0; i < capacidad; i++) {
            for (int j = 0; j < capacidad; j++) {
                nuevaMatriz[i][j] = matrizAdyacencia[i][j];
            }
        }
        
        matrizAdyacencia = nuevaMatriz;
        capacidad = nuevaCapacidad;
    }
    
    // Agregar una arista dirigida (usuario1 sigue a usuario2)
    public void agregarArista(int origen, int destino) {
        if (origen >= 0 && origen < numeroVertices && destino >= 0 && destino < numeroVertices) {
            matrizAdyacencia[origen][destino] = 1;
        }
    }
    
    // Eliminar una arista
    public void eliminarArista(int origen, int destino) {
        if (origen >= 0 && origen < numeroVertices && destino >= 0 && destino < numeroVertices) {
            matrizAdyacencia[origen][destino] = 0;
        }
    }
    
    // Verificar si existe una arista
    public boolean existeArista(int origen, int destino) {
        if (origen >= 0 && origen < numeroVertices && destino >= 0 && destino < numeroVertices) {
            return matrizAdyacencia[origen][destino] == 1;
        }
        return false;
    }
    
    // Obtener los vecinos (usuarios que sigue)
    public ListaEnlazada<Integer> obtenerVecinos(int vertice) {
        ListaEnlazada<Integer> vecinos = new ListaEnlazada<>();
        
        if (vertice >= 0 && vertice < numeroVertices) {
            for (int i = 0; i < numeroVertices; i++) {
                if (matrizAdyacencia[vertice][i] == 1) {
                    vecinos.agregar(i);
                }
            }
        }
        
        return vecinos;
    }
    
    // Obtener seguidores (usuarios que siguen a este)
    public ListaEnlazada<Integer> obtenerSeguidores(int vertice) {
        ListaEnlazada<Integer> seguidores = new ListaEnlazada<>();
        
        if (vertice >= 0 && vertice < numeroVertices) {
            for (int i = 0; i < numeroVertices; i++) {
                if (matrizAdyacencia[i][vertice] == 1) {
                    seguidores.agregar(i);
                }
            }
        }
        
        return seguidores;
    }
    
    // BFS para buscar amigos en común
    public ListaEnlazada<Integer> buscarAmigosEnComun(int usuario1, int usuario2) {
        ListaEnlazada<Integer> amigosEnComun = new ListaEnlazada<>();
        
        ListaEnlazada<Integer> siguiendo1 = obtenerVecinos(usuario1);
        ListaEnlazada<Integer> siguiendo2 = obtenerVecinos(usuario2);
        
        for (int i = 0; i < siguiendo1.tamanio(); i++) {
            Integer amigo = siguiendo1.obtener(i);
            if (siguiendo2.contiene(amigo)) {
                amigosEnComun.agregar(amigo);
            }
        }
        
        return amigosEnComun;
    }
    
    // BFS para recomendaciones (amigos de amigos)
    public ListaEnlazada<Integer> recomendarAmigos(int usuario) {
        ListaEnlazada<Integer> recomendaciones = new ListaEnlazada<>();
        boolean[] visitado = new boolean[numeroVertices];
        Cola<Integer> cola = new Cola<>();
        
        // Marcar usuario actual y sus amigos directos como visitados
        visitado[usuario] = true;
        ListaEnlazada<Integer> amigosDirectos = obtenerVecinos(usuario);
        
        for (int i = 0; i < amigosDirectos.tamanio(); i++) {
            Integer amigo = amigosDirectos.obtener(i);
            visitado[amigo] = true;
            cola.encolar(amigo);
        }
        
        // BFS para encontrar amigos de amigos
        while (!cola.estaVacia()) {
            int actual = cola.desencolar();
            ListaEnlazada<Integer> vecinosDelAmigo = obtenerVecinos(actual);
            
            for (int i = 0; i < vecinosDelAmigo.tamanio(); i++) {
                Integer candidato = vecinosDelAmigo.obtener(i);
                
                if (!visitado[candidato]) {
                    visitado[candidato] = true;
                    recomendaciones.agregar(candidato);
                    
                    // Limitar recomendaciones a 10
                    if (recomendaciones.tamanio() >= 10) {
                        return recomendaciones;
                    }
                }
            }
        }
        
        return recomendaciones;
    }
    
    public int getNumeroVertices() {
        return numeroVertices;
    }
}