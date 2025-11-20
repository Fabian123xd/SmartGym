/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.smartgym.model.datastructures;

/**
 *
 * @author usuario
 */
public class ColaCircularSemana {

    private String[] cola; //colas
    private int frente, fin, size;

    public ColaCircularSemana(int size) {
        this.size = size;
        cola = new String[size];
        frente = fin = -1;
    }

    public void enqueue(String dia) {
        if ((fin + 1) % size == frente) {
            System.out.println("Cola llena.");
            return;
        }
        if (frente == -1) frente = 0;
        fin = (fin + 1) % size;
        cola[fin] = dia;
    }

    public String dequeue() {
        if (frente == -1) {
            System.out.println("Cola vacía.");
            return null;
        }
        String dia = cola[frente];
        if (frente == fin) frente = fin = -1;
        else frente = (frente + 1) % size;
        return dia;
    }

    public String getItems() {
        if (frente == -1) {
            return "Sin plan semanal.";
        }

        StringBuilder sb = new StringBuilder();
        int i = frente;

        while (true) {
            sb.append("- ").append(cola[i]).append("\n");

            if (i == fin) break;
            i = (i + 1) % size;
        }

        return sb.toString();
    }

    public void clear() {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }
}
