/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.smartgym.model.datastructures;

/**
 *
 * @author usuario
 */
public class StackRecomendaciones {

    private String[] stack; // PILA
    private int top;

    public StackRecomendaciones(int size) {
        stack = new String[size];
        top = -1;
    }

    public void push(String rec) {
        if (top == stack.length - 1) {
            System.out.println("Pila llena.");
            return;
        }
        stack[++top] = rec;
    }

    public String pop() {
        if (top == -1) {
            System.out.println("Pila vacía.");
            return null;
        }
        return stack[top--];
    }

    public boolean isEmpty() {
        return top == -1;
    }

    // ⭐ NUEVO: obtener todos los elementos del stack
    public String getItems() {
        if (isEmpty()) {
            return "Sin recomendaciones.";
        }

        StringBuilder sb = new StringBuilder();
        for (int i = top; i >= 0; i--) {
            sb.append("- ").append(stack[i]).append("\n");
        }
        return sb.toString();
    }

    // ⭐ Opcional
    public int size() {
        return top + 1;
    }

    // ⭐ Opcional
    public String peek() {
        if (isEmpty()) return null;
        return stack[top];
    }

    // ⭐ Para depuración
    @Override
    public String toString() {
        return getItems();
    }

    public void clear() {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }
}