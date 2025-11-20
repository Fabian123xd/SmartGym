/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.smartgym.controller;
import com.google.gson.Gson;
import com.smartgym.model.Prediction;
import com.smartgym.model.User;

import java.io.*;
import java.net.HttpURLConnection;
import java.net.URL;

public class DLController {

    public Prediction predecir(User u) {

        try {
            URL url = new URL("http://localhost:5000/predict");
            HttpURLConnection con = (HttpURLConnection) url.openConnection();

            con.setRequestMethod("POST");
            con.setRequestProperty("Content-Type", "application/json");
            con.setDoOutput(true);

            // JSON que enviamos al modelo de deep learning
            String json = """
            {
              "peso": %f,
              "talla": %f,
              "edad": %d,
              "sexo": "%s"
            }
            """.formatted(
                    u.getPeso(),
                    u.getTalla(),
                    u.getEdad(),
                    u.getSexo()
            );

            con.getOutputStream().write(json.getBytes());

            BufferedReader br = new BufferedReader(
                    new InputStreamReader(con.getInputStream())
            );

            String response = br.readLine();

            Gson gson = new Gson();
            return gson.fromJson(response, Prediction.class);

        } catch (Exception e) {
            System.out.println("Error conectando al modelo DL: " + e.getMessage());
            return new Prediction(0, "normocalorica", "mixto");
        }
    }

    Prediction llamarModeloDL(User u) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }
}