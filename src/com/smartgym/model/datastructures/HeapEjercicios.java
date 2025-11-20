/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.smartgym.model.datastructures;

/**
 *
 * @author usuario
 */
public class HeapEjercicios {
  private String[] heap; //heap
    private int size;

    public HeapEjercicios(int capacidad) {
        heap = new String[capacidad];
        size = 0;
    }

    public void insertar(String ejercicio) {
        if (size == heap.length) {
            System.out.println("Heap lleno.");
            return;
        }
        heap[size] = ejercicio;
        int i = size;
        size++;

        while (i > 0 && heap[i].compareTo(heap[(i - 1) / 2]) < 0) {
            String temp = heap[i];
            heap[i] = heap[(i - 1) / 2];
            heap[(i - 1) / 2] = temp;
            i = (i - 1) / 2;
        }
    }

    public String extraerMin() {
        if (size == 0) return null;

        String min = heap[0];
        heap[0] = heap[size - 1];
        size--;

        heapify(0);
        return min;
    }

    private void heapify(int i) {
        int izq = 2 * i + 1;
        int der = 2 * i + 2;
        int menor = i;

        if (izq < size && heap[izq].compareTo(heap[menor]) < 0)
            menor = izq;

        if (der < size && heap[der].compareTo(heap[menor]) < 0)
            menor = der;

        if (menor != i) {
            String temp = heap[i];
            heap[i] = heap[menor];
            heap[menor] = temp;
            heapify(menor);
        }
    }
}

