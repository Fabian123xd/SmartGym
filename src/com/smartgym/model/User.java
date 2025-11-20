/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.smartgym.model;

/**
 *
 * @author usuario
 */
public class User {
    private double peso;
    private double talla;
    private int edad;
    private String sexo;

    public User(double peso, double talla, int edad, String sexo) {
        setPeso(peso);
        setTalla(talla);
        setEdad(edad);
        setSexo(sexo);
    }

    public double getPeso() { return peso; }
    public double getTalla() { return talla; }
    public int getEdad() { return edad; }
    public String getSexo() { return sexo; }

    public void setPeso(double peso) {
        if (peso <= 0) throw new IllegalArgumentException("El peso debe ser mayor a 0.");
        this.peso = peso;
    }

    public void setTalla(double talla) {
        if (talla <= 0) throw new IllegalArgumentException("La talla debe ser mayor a 0.");
        this.talla = talla;
    }

    public void setEdad(int edad) {
        if (edad <= 0) throw new IllegalArgumentException("La edad debe ser mayor a 0.");
        this.edad = edad;
    }

    public void setSexo(String sexo) {
        if (sexo == null || sexo.isEmpty()) throw new IllegalArgumentException("El sexo no puede estar vacío.");
        this.sexo = sexo;
    }
}
