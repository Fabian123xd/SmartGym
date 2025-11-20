/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.smartgym.controller;
import com.smartgym.model.*;
import com.smartgym.model.datastructures.*;
import com.smartgym.view.ResultView;

public class GymController {
    private LinkedListPeso historialPeso = new LinkedListPeso();
    private StackRecomendaciones recomendaciones = new StackRecomendaciones(10);
    private ColaCircularSemana planSemanal = new ColaCircularSemana(7);
    private ArbolRutinas arbolRutinas = new ArbolRutinas();
    private HeapEjercicios ejercicios = new HeapEjercicios(10);
    private DLController dlController = new DLController();

    public void procesarUsuario(User u) {
        // 🔹 Reiniciar estructuras (manteniendo tu estilo)
        historialPeso = new LinkedListPeso();
        recomendaciones = new StackRecomendaciones(10);
        planSemanal = new ColaCircularSemana(7);

        // Guardar peso actual
        historialPeso.addPeso(u.getPeso());

        // Calcular IMC
        double imc = calcularIMC(u.getPeso(), u.getTalla());

        // IA Deep Learning (mantengo tu método predecir)
        Prediction prediction = dlController.predecir(u);

        // Planes según DL
        DietPlan dieta = generarDieta(prediction.getDieta());
        WorkoutPlan rutina = generarRutina(prediction.getEntrenamiento());

        // Estructuras de datos
        llenarRecomendaciones(imc);
        llenarSemana(rutina);

        // Mostrar vista
        ResultView rv = new ResultView(
                imc,
                prediction,
                dieta,
                rutina,
                recomendaciones,
                planSemanal,
                historialPeso
        );
        rv.setVisible(true);
    }

    // ------------------------------
    // Lógica de negocio
    // ------------------------------

    private double calcularIMC(double peso, double talla) {
        return peso / (talla * talla);
    }

    private DietPlan generarDieta(String tipo) {
        switch (tipo.toLowerCase()) {
            case "hipocalorica":
                return new DietPlan("Avena + yogur", "Pollo + ensalada", "Pescado + verduras");
            case "normocalorica":
                return new DietPlan("Pan con huevo + fruta", "Arroz + pollo + ensalada", "Atún + pasta");
            case "hiperproteica":
                return new DietPlan("Huevos + avena + leche", "Arroz + carne + papa", "Pollo + camote");
            default:
                System.out.println("⚠ Tipo de dieta no reconocido: " + tipo);
                return new DietPlan("Desayuno genérico", "Almuerzo genérico", "Cena genérica");
        }
    }

    private WorkoutPlan generarRutina(String tipo) {
        switch (tipo.toLowerCase()) {
            case "cardio":
                return new WorkoutPlan("Trote 30 min", "Elíptica 20 min", "Bicicleta 25 min");
            case "mixto":
                return new WorkoutPlan("Circuito full body", "Cardio 15 min", "Fuerza ligera");
            case "fuerza":
                return new WorkoutPlan("Pecho y tríceps", "Espalda y bíceps", "Piernas");
            default:
                System.out.println("⚠ Tipo de rutina no reconocido: " + tipo);
                return new WorkoutPlan("Rutina genérica 1", "Rutina genérica 2", "Rutina genérica 3");
        }
    }

    private void llenarRecomendaciones(double imc) {
        if (imc < 18.5) {
            recomendaciones.push("Aumentar calorías");
            recomendaciones.push("Entrenar fuerza 3x semana");
        } else if (imc < 25) {
            recomendaciones.push("Mantener dieta actual");
            recomendaciones.push("Entrenamiento mixto recomendado");
        } else {
            recomendaciones.push("Reducir calorías");
            recomendaciones.push("Cardio 30 min diarios");
        }
    }

    private void llenarSemana(WorkoutPlan rutina) {
        planSemanal.enqueue(rutina.getDia1());
        planSemanal.enqueue(rutina.getDia2());
        planSemanal.enqueue(rutina.getDia3());
        planSemanal.enqueue("Descanso");
        planSemanal.enqueue(rutina.getDia1());
        planSemanal.enqueue("Cardio suave");
        planSemanal.enqueue("Descanso");
    }
}