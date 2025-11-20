/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.smartgym.view;

import javax.swing.*;
import java.awt.*;
import com.smartgym.model.Prediction;
import com.smartgym.model.DietPlan;
import com.smartgym.model.WorkoutPlan;
import com.smartgym.model.datastructures.StackRecomendaciones;
import com.smartgym.model.datastructures.ColaCircularSemana;
import com.smartgym.model.datastructures.LinkedListPeso;
import com.smartgym.model.datastructures.ArbolRutinas;

public class ResultView extends JFrame {

    public ResultView(
            double imc,   // ✅ corregido: usar double
            Prediction prediction,
            DietPlan dieta,
            WorkoutPlan rutina,
            StackRecomendaciones recomendaciones,
            ColaCircularSemana planSemanal,
            LinkedListPeso historialPeso
    ) {

        setTitle("Resultados SmartGym");
        setSize(520, 750); // un poco más alto para incluir el árbol
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        setLayout(new GridBagLayout());

        // ---------- PANEL CARD ----------
        JPanel card = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2 = (Graphics2D) g;
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2.setColor(new Color(250, 250, 250));
                g2.fillRoundRect(0, 0, getWidth(), getHeight(), 35, 35);
            }
        };

        card.setPreferredSize(new Dimension(460, 700));
        card.setOpaque(false);
        card.setLayout(new GridBagLayout());

        GridBagConstraints c = new GridBagConstraints();
        c.insets = new Insets(12, 12, 12, 12);
        c.fill = GridBagConstraints.HORIZONTAL;

        // ---------- TÍTULO ----------
        JLabel lblTitulo = new JLabel("RESULTADOS SMARTGYM", JLabel.CENTER);
        lblTitulo.setFont(new Font("Segoe UI", Font.BOLD, 26));
        lblTitulo.setForeground(new Color(30, 90, 180));

        c.gridx = 0; 
        c.gridy = 0; 
        c.gridwidth = 2;
        card.add(lblTitulo, c);

        // ---------- BLOQUE IMC ----------
        JTextArea txtIMC = crearBloque(
                "IMC CALCULADO: " + imc +
                "\nNivel DL: " + prediction.getNivel() +
                "\nDieta sugerida: " + prediction.getDieta() +
                "\nEntrenamiento sugerido: " + prediction.getEntrenamiento()
        );
        agregarBloque(card, c, txtIMC, 1);

        // ---------- BLOQUE DIETA ----------
        JTextArea txtDieta = crearBloque(
                "PLAN DE DIETA:\n\n" +
                "Desayuno: " + dieta.getDesayuno() + "\n" +
                "Almuerzo: " + dieta.getAlmuerzo() + "\n" +
                "Cena: " + dieta.getCena()
        );
        agregarBloque(card, c, txtDieta, 2);

        // ---------- BLOQUE RUTINA ----------
        JTextArea txtRutina = crearBloque(
                "RUTINA RECOMENDADA:\n\n" + rutina.getRutina()
        );
        agregarBloque(card, c, txtRutina, 3);

        // ---------- BLOQUE RECOMENDACIONES ----------
        JTextArea txtRec = crearBloque(
                "RECOMENDACIONES:\n\n" + recomendaciones.getItems()
        );
        agregarBloque(card, c, txtRec, 4);

        // ---------- BLOQUE PLAN SEMANAL ----------
        JTextArea txtPlan = crearBloque(
                "PLAN SEMANAL (Cola):\n\n" + planSemanal.getItems()
        );
        agregarBloque(card, c, txtPlan, 5);

        // ---------- BLOQUE HISTORIAL PESO ----------
        JTextArea txtHist = crearBloque(
                "HISTORIAL DE PESO:\n\n" + historialPeso.getItems()
        );
        agregarBloque(card, c, txtHist, 6);

        // ---------- BLOQUE ÁRBOL DE RUTINAS ----------
        ArbolRutinas arbol = new ArbolRutinas();
        JTextArea txtArbol = crearBloque(
                "ÁRBOL DE RUTINAS (InOrder):\n\n" + arbol.getRutinasInOrder()
        );
        agregarBloque(card, c, txtArbol, 7);

        add(card);
        setVisible(true);
    }

    // ---------- Crear área de texto bonita ----------
    private JTextArea crearBloque(String texto) {
        JTextArea area = new JTextArea(texto);
        area.setEditable(false);
        area.setFont(new Font("Segoe UI", Font.PLAIN, 15));
        area.setLineWrap(true);
        area.setWrapStyleWord(true);
        area.setBackground(new Color(245, 245, 245));
        area.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(200, 200, 200), 2),
                BorderFactory.createEmptyBorder(10, 10, 10, 10)
        ));
        return area;
    }

    // ---------- Agregar bloque al panel ----------
    private void agregarBloque(JPanel panel, GridBagConstraints c, JTextArea area, int fila) {
        c.gridy = fila; 
        c.gridx = 0; 
        c.gridwidth = 2;
        panel.add(area, c);
    }
        }