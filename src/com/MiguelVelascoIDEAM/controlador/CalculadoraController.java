package com.MiguelVelascoIDEAM.controlador;

import com.MiguelVelascoIDEAM.modelo.*;
import com.MiguelVelascoIDEAM.vista.CalculadoraView;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.ItemEvent;
import java.awt.event.ItemListener;

public class CalculadoraController {
    private CalculadoraView view;
    private Validaciones validaciones;
    private Deducibles deducibles;
    private Extras extras;
    private Pago pago;

    // Constructor de la clase, se encarga de inicializar los componentes necesarios.
    public CalculadoraController(CalculadoraView view, Validaciones validaciones, Deducibles deducibles, Extras extras, Pago pago) {
        this.view = view;
        this.validaciones = validaciones;
        this.deducibles = deducibles;
        this.extras = extras;
        this.pago = pago;


        /**
         * Método que se activa cuando se produce una acción en un botón o componente de la interfaz gráfica.
         * @param e Evento de acción generado, en este caso al oprmir el botón limpiar
         */
        view.getBtnLimpiar().addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                limpiarCampos();
            }

            /**
             * Método que limpia los campos de la interfaz gráfica.
             * Se usa cuando el usuario desea reiniciar el formulario.
             */
            public void limpiarCampos() {
                view.getCmbCargo().setSelectedIndex(0);
                view.getFtxtDiasLaborados().setText("");
                view.getTxtHoraDominicalOFestiva().setText("");
                view.getTxtRecargoNocturno().setText("");
                view.getCbAuxilioDeTransporte().setSelected(false);
                view.getCbSubsidioDeAlimentacion().setSelected(false);
                view.getTxtPrestamos().setText("");
                view.getCbAportePension().setSelected(false);
                view.getCbAporteSalud().setSelected(false);
                view.getCbAfiliadoASindicato().setSelected(false);
                view.getJlNumeroDeHoraExtraDomOFestNoctSinLiquidar().setText("");
                view.getJlNumeroDeHorasExtrasDomOFestDiurnasSinLiquidar().setText("");
                view.getJlNumeroDeHorasExtrasNocturnasSinLiquidar().setText("");
                view.getJlNumeroDeHorasExtrasDiurnaSinLiquidar().setText("");
                view.getTxtHoraExtraDomNoct().setText("");
                view.getTxtHoraExtraDomDiurna().setText("");
                view.getTxtHoraExtraNocturna().setText("");
                view.getTxtHoraExtraDiurna().setText("");
                view.getJlAsignacionBasicaEnPesos().setText("");
                view.getJlHoraExtraDiurnaOrdinariaEnPesos().setText("");
                view.getJlAuxilioTransporteEnPesos().setText("");
                view.getJlSubsidioDeAlimentacionEnPesos().setText("");
                view.getJlHoraExtraDomNocturnaEnPesos().setText("");
                view.getJlHoraDominicalFestivaEnPesos().setText("");
                view.getJlHoraExtraDomDiurnaEnPesos().setText("");
                view.getJlRecargoNocturnoOrdinarioEnPesos().setText("");
                view.getJlHoraExtraNocturnaEnPesos().setText("");
                view.getJlAportePensionEnPesos().setText("");
                view.getJlAporteSaludEnPesos().setText("");
                view.getJlAporteSindicatoEnPesos().setText("");
                view.getJlPrestamoEnPesos().setText("");
                view.getJlTotalEnPesos().setText("");
            }
        });


        /**
         * Método que se activa cuando cambia el estado de un componente seleccionable (checkbox, combobox, etc.).
         * @param e Evento de cambio de estado generado.
         */
        view.getCmbCargo().addItemListener(new ItemListener() {
            @Override
            public void itemStateChanged(ItemEvent e) {
                if (e.getStateChange() == ItemEvent.SELECTED) {
                    validaciones.actualizarEstadoAuxilioDeTransporte();
                    validaciones.actualizarEstadoSubsidioDeAlimento();

                }
            }
        });


        /**
         * Método para calcular el salario, dentro estan los metedos que se
         * ejecutan para dicha accion
         */
        view.getBtnCalcular().addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                int index = view.getCmbCargoIndex();
                String cargo = view.getCmbCargoItem();
                int salario = Salarios.calcularSalario(index);
                System.out.println("Índice seleccionado: " + index + " cargo: " + cargo + " su salario es: " + salario);

                int diasLaborados = validaciones.obtenerDiasLaborados();
                System.out.println("Ud trabajó " + diasLaborados + " días");

                int sueldo = Pago.asignacionBasica(salario, diasLaborados);
                System.out.println("Su salario es " + sueldo + " por trabajar " + diasLaborados + " días");

                FormatoNumerico.formatearNumero(view.getJlAsignacionBasicaEnPesos(), sueldo);

                // Calcular pago horas dominicales o Festivas
                calcularPagoPorHorasDominicalesOFestivas(salario);

                // Calcular pago Recargo Nocturno
                calcularRecargoNocturno(salario);

                // Auxilio de transporte
                actualizarAuxilioTransporte();

                // Subsidio de alimento
                actualizarSubsidioDeAlimento();

                // Descuentos
                deducibles.aplicarPrestamos();

                // Aporte Sindicato
                deducibles.aplicarDescuentoSindicato();

                // Extras
                extras.ExtrasACancelar();

                // Aporte Salud
                deducibles.aplicarDescuentoAporteSalud();

                //Aporte Pensión
                deducibles.aplicarDescuentoAportePension();

                //Total a Pagar
                pago.salarioAPagar();

            }


            /**
             * Calcula el valor a pagar por horas dominicales o festivas trabajadas.
             * Se usa para calcular cuánto se debe pagar por este tipo de horas adicionales.
             */
            private void calcularPagoPorHorasDominicalesOFestivas(int salario) {
                double horasDominicalesOFestivas = validaciones.obtenerHorasDominicalesOFestivas();
                System.out.println("Horas dominicales/festivas trabajadas: " + horasDominicalesOFestivas);

                int valorAPagarPorHoraDominicalOFestiva = Pago.calcularHoraDominicalOFestiva(salario, horasDominicalesOFestivas);
                System.out.println("Valor a pagar por horas dominicales/festivas: " + valorAPagarPorHoraDominicalOFestiva);

                FormatoNumerico.formatearNumero(view.getJlHoraDominicalFestivaEnPesos(), valorAPagarPorHoraDominicalOFestiva);
            }


            /**
             * Calcula el recargo nocturno para los empleados que trabajan en horarios nocturnos.
             * Aplica los valores correspondientes de recargo según la normativa laboral.
             */
            private void calcularRecargoNocturno(int salario) {
                double recargoNocturno = validaciones.obtenerRecargoNocturno();
                System.out.println("El total de recargo nocturno es de " + recargoNocturno);

                double valorAPagarPorRecargoNocturno = Pago.calcularRecargoNocturno(salario, recargoNocturno);
                System.out.println("Valor a pagar por recargo nocturno: " + valorAPagarPorRecargoNocturno);

                FormatoNumerico.formatearNumero(view.getJlRecargoNocturnoOrdinarioEnPesos(), valorAPagarPorRecargoNocturno);
            }


            /**
             * Actualiza el valor del auxilio de transporte dependiendo del salario del empleado.
             * Solo algunos empleados tienen derecho a este auxilio.
             */
            private void actualizarAuxilioTransporte() {
                validaciones.actualizarEstadoAuxilioDeTransporte();
                int auxilioTransporte = pago.valorDeAuxilioDeTransporte(view.getCbAuxilioDeTransporte());
                FormatoNumerico.formatearNumero(view.getJlAuxilioTransporteEnPesos(), auxilioTransporte);
            }


            /**
             * Calcula si el empleado tiene derecho al subsidio de alimentación y actualiza su valor.
             * Se usa para sumar el beneficio si aplica.
             */
            private void actualizarSubsidioDeAlimento() {
                validaciones.actualizarEstadoSubsidioDeAlimento();
                int subsidioAlimento = pago.valorDeSubsidioDeAlimentacion(view.getCbSubsidioDeAlimentacion());
                FormatoNumerico.formatearNumero(view.getJlSubsidioDeAlimentacionEnPesos(), subsidioAlimento);
            }


        });


    }
}