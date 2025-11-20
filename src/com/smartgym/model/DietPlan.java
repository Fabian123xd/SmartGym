/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.smartgym.model;

/**
 *
 * @author usuario
 */
public class DietPlan {
  private String desayuno;
    private String almuerzo;
    private String cena;

    public DietPlan(String desayuno, String almuerzo, String cena) {
        this.desayuno = desayuno;
        this.almuerzo = almuerzo;
        this.cena = cena;
    }

    public String getDesayuno() { return desayuno; }
    public String getAlmuerzo() { return almuerzo; }
    public String getCena() { return cena; }

}