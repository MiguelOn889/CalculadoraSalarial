package com.MiguelVelascoIDEAM.modelo;

import javax.swing.*;
import java.text.DecimalFormat;

public class FormatoNumerico {

    /**
     * Formatea asigna un formato a la variable formateador y esta se le aplica al label
     * y al valor que tiene el label
     */
    public static void formatearNumero(JLabel jLabel, double valor){
        // Crear un formateador de número con separadores de miles
        DecimalFormat formateador = new DecimalFormat("#,###");
        jLabel.setText(formateador.format(valor));
    }

    /**
     * coge los valores en los textfield los pasa de string a double
     * para luego poder hacer verificaciones
     * si el usuario ingresa una letra manda un mensaje de error
     * el error esta en la clase Errores
     */
    public static double convertirDecimal(JTextField jTextField, String mensajeError){
        String texto = jTextField.getText().trim();
        if (!texto.isEmpty()){
            try {
                double valor = Double.parseDouble(texto);
                return valor;
            }catch (NumberFormatException e) {
                Errores.mostrarError(mensajeError);
            }
        } return 0;
    }

    /**
     * coge los valores en los label quita el formato con el que estaban presentados
     * para poder sumarlos, y tenerlo como enteros
     */
    public static int convertirLabelANumero(JLabel jLabel) {
        String texto = jLabel.getText().trim(); // Obtiene el texto del JLabel y elimina espacios

        // Reemplaza los puntos que separan los miles
        texto = texto.replace(".", "");
        try {
            return Integer.parseInt(texto); // Convierte a número entero
        } catch (NumberFormatException e) {
            System.err.println("Error: El texto '" + texto + "' no es un número válido.");
            return 0;
        }
    }

}
