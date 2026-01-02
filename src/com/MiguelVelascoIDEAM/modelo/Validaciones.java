package com.MiguelVelascoIDEAM.modelo;

import com.MiguelVelascoIDEAM.vista.CalculadoraView;

import javax.swing.*;
import java.security.PublicKey;
import java.text.Normalizer;

public class Validaciones {

    private CalculadoraView view;

    public Validaciones(CalculadoraView view){
        this.view = view;
    }

    /**
     * Obteiene el sueldo apartir del la lista desplegable
     * del comboBox
     */
    public int obtenerSalario(JComboBox jComboBox){
        int index = jComboBox.getSelectedIndex();
        return Salarios.calcularSalario(index);
    }

    /**
     * Metodo para obttener los dias laborados
     */
    public int obtenerDiasLaborados() {

        String texto = view.getFtxtDiasLaborados().getText().trim(); // Eliminar espacios en blanco

        if (!texto.isEmpty()) {
            try {
                int dias = Integer.parseInt(texto);

                if (dias < 1 || dias > Constantes.DIAS_DEL_MES) { // Validar rango de días
                    Errores.mostrarError("El número de días debe estar entre 1 y " + Constantes.DIAS_DEL_MES);
                    return 0; // Retorna 0 si el valor está fuera del rango
                } else {
                    System.out.println("Días laborados: " + dias);
                    return dias; // Retorna el número de días si es válido
                }
            } catch (NumberFormatException e) {
                Errores.mostrarError("Por favor, ingrese un número válido de días laborados.");
                return 0; // Retorna 0 si la entrada no es un número
            }
        } else {
            Errores.mostrarError("Por favor ingrese los días laborados.");
            return 0; // Retorna 0 si el campo está vacío
        }
    }

    /**
     * Metodo para obttener tener las horas extras y luego se se pasa
     * el formateador de la clase formato
     */
    public double obtenerHorasDominicalesOFestivas() {
        return FormatoNumerico.convertirDecimal(view.getTxtHoraDominicalOFestiva(), "Por favor, ingrese un número válido de horas Dominicales o Festivas.");
    }

    /**
     * Metodo para obttener tener las del recargo nocturno s y luego se se pasa
     * el formateador de la clase formato
     */
    public double obtenerRecargoNocturno(){
         return FormatoNumerico.convertirDecimal(view.getTxtRecargoNocturno(), "Por favor, ingrese un número válido de recargos nocturno.");
    }

    /**
     * Metodo para saber si el trabajador tiene el derecho al auxilio de trabajo
     * esto dependiendo de las constantes.
     */
    public void actualizarEstadoAuxilioDeTransporte(){
        int salario = obtenerSalario(view.getCmbCargo());
        if (salario > Constantes.TOPE_MAXIMO_DE_SALARIO_PARA_AUXILIO_DE_TRANSPORTE){
            view.getCbAuxilioDeTransporte().setSelected(false);
            view.getCbAuxilioDeTransporte().setEnabled(false);
        } else view.getCbAuxilioDeTransporte().setEnabled(true);
    }

    /**
     * Metodo para saber si el trabajador tiene el derecho al auxilio de alimento
     * esto dependiendo de las constantes.
     */
    public void actualizarEstadoSubsidioDeAlimento(){
        int salario = obtenerSalario(view.getCmbCargo());
        if(salario > Constantes.TOPE_MAXIMO_DE_SALARIO_PARA_SUBSIDIO_DE_ALIMENTO){
            view.getCbSubsidioDeAlimentacion().setSelected(false);
            view.getCbSubsidioDeAlimentacion().setEnabled(false);
        } else view.getCbSubsidioDeAlimentacion().setEnabled(true);
    }

    public double obtenerPrestamo(){
        return FormatoNumerico.convertirDecimal(view.getTxtPrestamos(), "Por favor, ingrese un valor correcto en Descuentos.");
    }

    /**
     * Metodo para verificar si el checkbox esta activado o seleccionado
     */
    public boolean obtenerAfiliacionSindicato(){
        return view.getCbAfiliadoASindicato().isSelected();
    }

    public boolean obtenerAporteSalud(){
        return view.getCbAporteSalud().isSelected();
    }

    public boolean obtenerAportePension(){
        return view.getCbAportePension().isSelected();
    }

    /**
     * Metodo para saber si el trabajador tiene el derecho de que se le paguen
     * las horas extras.
     */
    public boolean generacionDeExtras(){
        int salario = obtenerSalario(view.getCmbCargo());
        return  salario <= Constantes.TOPE_MAXIMO_DE_SALARIO_PARA_GENERAR_EXTRAS;
    }

}
