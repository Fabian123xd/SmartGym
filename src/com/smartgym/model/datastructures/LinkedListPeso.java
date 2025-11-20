/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.smartgym.model.datastructures;

/**
 *
 * @author usuario
 */
public class LinkedListPeso {

    private NodePeso head; // Lista Enlazada

    public LinkedListPeso() {
        this.head = null;
    }

    // Insertar al inicio
   public void addPeso(double peso) {
    NodePeso nuevo = new NodePeso(peso);

    if (head == null) {
        head = nuevo;
        return;
    }

    NodePeso temp = head;
    while (temp.next != null) {
        temp = temp.next;
    }
    temp.next = nuevo;
}

    // Mostrar lista
    public void printList() {
        NodePeso temp = head;
        while (temp != null) {
            System.out.println(temp.peso + " kg");
            temp = temp.next;
        }
    }

    // Buscar un peso
    public boolean contains(double peso) {
        NodePeso temp = head;
        while (temp != null) {
            if (temp.peso == peso) return true;
            temp = temp.next;
        }
        return false;
    }

    // ⭐ NUEVO: Obtener contenido de la lista en String
    public String getItems() {
        if (head == null) {
            return "Sin historial de peso registrado.";
        }

        StringBuilder sb = new StringBuilder();
        NodePeso temp = head;

        while (temp != null) {
            sb.append("- ").append(temp.peso).append(" kg\n");
            temp = temp.next;
        }

        return sb.toString();
    }
}
