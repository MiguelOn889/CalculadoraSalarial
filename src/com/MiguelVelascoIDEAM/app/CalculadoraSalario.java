package com.MiguelVelascoIDEAM.app;

import com.MiguelVelascoIDEAM.controlador.CalculadoraController;
import com.MiguelVelascoIDEAM.modelo.Deducibles;
import com.MiguelVelascoIDEAM.modelo.Extras;
import com.MiguelVelascoIDEAM.modelo.Pago;
import com.MiguelVelascoIDEAM.modelo.Validaciones;
import com.MiguelVelascoIDEAM.vista.CalculadoraView;

import javax.swing.*;


public class CalculadoraSalario {

    /**
     * Método principal que inicia la ejecución del programa.
     * @param args Argumentos de línea de comandos (no utilizados en esta aplicación).
     */
    public static void main(String[] args) {
        // Crear la ventana principal
        JFrame frame = new JFrame("Calculadora de Salario");
        frame.setIconImage(new ImageIcon("/Users/norellabernal/Desktop/java-cursos/5_curso/api_final/calculadora/src/com/MiguelVelascoIDEAM/images/Ideam_(Colombia)_logo32x32png.png").getImage());

        CalculadoraView view = new CalculadoraView(); // Instancia la vista
        Validaciones validaciones = new Validaciones(view); // Instancia la clase de validaciones recibe view
        Pago pago = new Pago(view, validaciones); // Instancia de pago, recibe view y validaciones
        Deducibles deducibles = new Deducibles(view, validaciones, pago); // Instancia para las deducciones recibe view, validaciones y pago
        Extras extras = new Extras(view, validaciones); // instancia de extras, recibe viewm y validaciones
            
        // Conectar el Controller con la Vista
        CalculadoraController controller = new CalculadoraController(view, validaciones,deducibles, extras, pago);

        //configuracion de ventana principal
        frame.setContentPane(view.getMainPanel()); //Se establece el MainPanel de la vista (view) como el contenido principal de la ventana (frame)
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE); // se cierra la ventana se cierra el programa
        frame.pack(); // Ajusta automáticamente el tamaño de la ventana según sus componentes.
        frame.setLocationRelativeTo(null); // Centrar la ventana
        frame.setVisible(true); // es visible la ventana
    }

}