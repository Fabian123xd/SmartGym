/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package com.smartgym.view;

import javax.swing.*;
import java.awt.*;
import java.awt.geom.RoundRectangle2D;
import com.smartgym.model.User;
import com.smartgym.controller.GymController;

public class MainView extends JFrame {

    private JTextField txtPeso, txtTalla, txtEdad;
    private JComboBox<String> cboSexo;
    private JButton btnCalcular;

    public MainView() {

        // Ventana principal
        setTitle("SmartGym - Datos del Usuario");
        setSize(450, 420);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new GridBagLayout()); // Centrado total

        // PANEL TIPO “CARD”
        JPanel card = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2 = (Graphics2D) g;
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2.setColor(new Color(245, 245, 245));
                g2.fillRoundRect(0, 0, getWidth(), getHeight(), 35, 35);
            }
        };

        card.setLayout(new GridBagLayout());
        card.setPreferredSize(new Dimension(380, 350));
        card.setOpaque(false);

        GridBagConstraints c = new GridBagConstraints();
        c.insets = new Insets(10, 10, 10, 10);
        c.fill = GridBagConstraints.HORIZONTAL;

        // ----- Título -----
        JLabel lblTitulo = new JLabel("SMARTGYM", JLabel.CENTER);
        lblTitulo.setFont(new Font("Segoe UI", Font.BOLD, 28));
        lblTitulo.setForeground(new Color(40, 90, 180));

        c.gridx = 0; c.gridy = 0; c.gridwidth = 2;
        card.add(lblTitulo, c);

        // Campos estilo moderno
        txtPeso = crearCampoTexto();
        txtTalla = crearCampoTexto();
        txtEdad = crearCampoTexto();

        cboSexo = new JComboBox<>(new String[]{"Hombre", "Mujer"});
        cboSexo.setFont(new Font("Segoe UI", Font.PLAIN, 16));
        cboSexo.setBackground(Color.WHITE);
        cboSexo.setBorder(BorderFactory.createEmptyBorder(5, 5, 5, 5));

        // Añadir campos
        c.gridwidth = 1;

        agregarCampo(card, c, "Peso (kg):", txtPeso, 1);
        agregarCampo(card, c, "Talla (m):", txtTalla, 2);
        agregarCampo(card, c, "Edad:", txtEdad, 3);
        agregarCampo(card, c, "Sexo:", cboSexo, 4);

        // Botón moderno
        btnCalcular = crearBotonModerno("Calcular");
        btnCalcular.addActionListener(e -> procesar());

        c.gridx = 0; c.gridy = 5; c.gridwidth = 2;
        card.add(btnCalcular, c);

        add(card);

        setVisible(true);
    }

    // Crea un campo de texto bonito
    private JTextField crearCampoTexto() {
        JTextField txt = new JTextField();
        txt.setPreferredSize(new Dimension(200, 35));
        txt.setFont(new Font("Segoe UI", Font.PLAIN, 16));
        txt.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(200, 200, 200), 2),
                BorderFactory.createEmptyBorder(5, 8, 5, 8)
        ));
        return txt;
    }

    // Crea un botón moderno redondeado
    private JButton crearBotonModerno(String texto) {
        JButton btn = new JButton(texto) {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g;
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2.setColor(new Color(40, 90, 180));
                g2.fillRoundRect(0, 0, getWidth(), getHeight(), 20, 20);
                super.paintComponent(g);
            }

            @Override
            public void setContentAreaFilled(boolean b) {} // evita fondo clásico
        };

        btn.setForeground(Color.WHITE);
        btn.setFont(new Font("Segoe UI", Font.BOLD, 16));
        btn.setBorder(new RoundedBorder(20));
        btn.setFocusPainted(false);
        btn.setPreferredSize(new Dimension(150, 40));
        return btn;
    }

    // Añade fila con label + input
    private void agregarCampo(JPanel card, GridBagConstraints c, String label, JComponent campo, int fila) {
        JLabel lbl = new JLabel(label);
        lbl.setFont(new Font("Segoe UI", Font.PLAIN, 16));

        c.gridx = 0; c.gridy = fila;
        card.add(lbl, c);

        c.gridx = 1;
        card.add(campo, c);
    }

    // Borde redondeado para el botón
    class RoundedBorder implements javax.swing.border.Border {
        private int radius;
        RoundedBorder(int radius) { this.radius = radius; }
        public Insets getBorderInsets(Component c) { return new Insets(0, 0, 0, 0); }
        public boolean isBorderOpaque() { return false; }
        public void paintBorder(Component c, Graphics g, int x, int y, int width, int height) {}
    }

    // Procesar datos
    private void procesar() {
    try {
        double peso = Double.parseDouble(txtPeso.getText());
        double talla = Double.parseDouble(txtTalla.getText());
        int edad = Integer.parseInt(txtEdad.getText());
        String sexo = cboSexo.getSelectedItem().toString();

        User u = new User(peso, talla, edad, sexo);

        GymController controller = new GymController();
        controller.procesarUsuario(u);

    } catch (NumberFormatException ex) {
        JOptionPane.showMessageDialog(this,
                "Los campos deben contener números válidos.",
                "Error de formato",
                JOptionPane.ERROR_MESSAGE);
    } catch (IllegalArgumentException ex) {
        JOptionPane.showMessageDialog(this,
                ex.getMessage(),
                "Error de validación",
                JOptionPane.ERROR_MESSAGE);
    }
}
     }
