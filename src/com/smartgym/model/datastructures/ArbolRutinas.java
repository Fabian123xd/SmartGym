/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.smartgym.model.datastructures;

/**
 *
 * @author usuario
 */
public class ArbolRutinas {
    private NodoArbol raiz; // Árbol binario

    public ArbolRutinas() {
        raiz = new NodoArbol("Rutina");

        raiz.izquierda = new NodoArbol("Cardio");
        raiz.derecha = new NodoArbol("Fuerza");

        raiz.izquierda.izquierda = new NodoArbol("Cardio Suave");
        raiz.izquierda.derecha = new NodoArbol("Cardio Intenso");

        raiz.derecha.izquierda = new NodoArbol("Fuerza Básica");
        raiz.derecha.derecha = new NodoArbol("Fuerza Avanzada");
    }

    // Recorrido InOrder que imprime en consola (para depuración)
    public void recorrerInOrder(NodoArbol nodo) {
        if (nodo != null) {
            recorrerInOrder(nodo.izquierda);
            System.out.println(nodo.valor);
            recorrerInOrder(nodo.derecha);
        }
    }

    // ✅ Nuevo: Recorrido InOrder que devuelve un String
    public String getRutinasInOrder() {
        StringBuilder sb = new StringBuilder();
        recorrerInOrderString(raiz, sb);
        return sb.toString();
    }

    private void recorrerInOrderString(NodoArbol nodo, StringBuilder sb) {
        if (nodo != null) {
            recorrerInOrderString(nodo.izquierda, sb);
            sb.append("- ").append(nodo.valor).append("\n");
            recorrerInOrderString(nodo.derecha, sb);
        }
    }

    public NodoArbol getRaiz() {
        return raiz;
    }
}