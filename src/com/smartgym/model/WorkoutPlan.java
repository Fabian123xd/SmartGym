/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.smartgym.model;

/**
 *
 * @author usuario
 */
public class WorkoutPlan {
      private String dia1;
    private String dia2;
    private String dia3;

    public WorkoutPlan(String dia1, String dia2, String dia3) {
        this.dia1 = dia1;
        this.dia2 = dia2;
        this.dia3 = dia3;
    }

    public String getDia1() { return dia1; }
    public String getDia2() { return dia2; }
    public String getDia3() { return dia3; }

    public String getRutina() {
    return "Día 1: " + dia1 + "\n" +
           "Día 2: " + dia2 + "\n" +
           "Día 3: " + dia3;
}

}