/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.smartgym.model;

/**
 *
 * @author usuario
 */
public class Prediction {
    private int nivel;             // 0,1,2 (principiante, intermedio, avanzado)
    private String dieta;          // hipocalórica, normocalórica, hiperproteica
    private String entrenamiento;  // fuerza, cardio, mixto

    // 🔹 Constructor vacío (necesario para Gson)
    public Prediction() {
    }

    public Prediction(int nivel, String dieta, String entrenamiento) {
        this.nivel = nivel;
        this.dieta = dieta;
        this.entrenamiento = entrenamiento;
    }

    public int getNivel() { return nivel; }
    public String getDieta() { return dieta; }
    public String getEntrenamiento() { return entrenamiento; }
}

