package com.MiguelVelascoIDEAM.modelo;

import javax.swing.*;

public class Errores {

    public static void mostrarError(String mensaje){
        JOptionPane.showMessageDialog(null, mensaje, "Error", JOptionPane.ERROR_MESSAGE);
    }
}
