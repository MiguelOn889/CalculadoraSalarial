package com.MiguelVelascoIDEAM.modelo;

import com.MiguelVelascoIDEAM.vista.CalculadoraView;

import javax.swing.*;

public class Deducibles {

    private CalculadoraView view;
    private Validaciones validaciones;
    private Pago pago;

    public Deducibles(CalculadoraView view, Validaciones validaciones, Pago pago) {
        this.view = view;
        this.validaciones = validaciones;
        this.pago = pago;
    }

    /**
     * Calcula el valor total de los préstamos que el empleado debe pagar en su salario.
     * Puede incluir préstamos personales o anticipos de nómina.
     * @return Valor total de los descuentos por préstamos.
     */
    public void aplicarPrestamos() {
        double prestamo = validaciones.obtenerPrestamo();
        FormatoNumerico.formatearNumero(view.getJlPrestamoEnPesos(), prestamo);
    }

    /**
     * Calcula el descuento por afiliación a un sindicato si el empleado está afiliado.
     * Se descuenta un porcentaje del salario según la normativa del sindicato.
     * @return Valor del descuento por afiliación sindical.
     */
    public void aplicarDescuentoSindicato() {
        int salario = validaciones.obtenerSalario(view.getCmbCargo());
        int descuento = validaciones.obtenerAfiliacionSindicato() ? (int) (salario * Constantes.AFILIACION_SINDICATO) : 0;
        FormatoNumerico.formatearNumero(view.getJlAporteSindicatoEnPesos(), descuento);
    }

    /**
     * Calcula el descuento por salud que se aplica al salario del empleado.
     * Generalmente, se calcula como un porcentaje del salario base.
     * @return Valor del descuento por salud.
     */
    public void aplicarDescuentoAporteSalud() {
        int salario = pago.salarioTotalSinDeducciones();
        int descuento = validaciones.obtenerAporteSalud() ? (int) Math.ceil(salario * Constantes.APORTE_SALUD):0;
        System.out.println("aporte de salud" + descuento);
        FormatoNumerico.formatearNumero(view.getJlAporteSaludEnPesos(), descuento);
    }


    /**
     * Calcula el descuento por pensión que se aplica al salario del empleado.
     * Este descuento es obligatorio y se basa en un porcentaje del salario base.
     * @return Valor del descuento por pensión.
     */
    public void aplicarDescuentoAportePension() {
        int salario = pago.salarioTotalSinDeducciones();
        int descuento = validaciones.obtenerAportePension() ? (int) Math.ceil(salario * Constantes.APORTE_PENSION):0;
        System.out.println("aporte pension " + descuento);
        FormatoNumerico.formatearNumero(view.getJlAportePensionEnPesos(), descuento);
    }

}
