package com.MiguelVelascoIDEAM.modelo;

import com.MiguelVelascoIDEAM.vista.CalculadoraView;
import javax.swing.*;

public class Pago {

    private CalculadoraView view;
    private Validaciones validaciones;

    public Pago(CalculadoraView view, Validaciones validaciones) {
        this.view = view;
        this.validaciones = validaciones;
    }

    public static int asignacionBasica(int salario, int diasLaborados) {
        return (salario / Constantes.DIAS_DEL_MES) * diasLaborados;
    }

    /**
     * Calcula el salario neto del empleado después de aplicar deducciones y devengos.
     * Este método se encarga de restar descuentos y sumar bonificaciones al salario base.
     * @return El salario neto que recibirá el empleado.
     */
    public static int calcularHoraDominicalOFestiva(int salario, double horas) {
        double valorHora = ((double) salario / Constantes.DIAS_DEL_MES) / Constantes.JORNADA_LABORAL_POR_HORA
                * Constantes.INCREMENTO_HORA_DOMINICAL_FESTIVA;
        return (int) (valorHora * horas);
    }


    /**
     * Calcula el recargo nocturno que devengo el trabajador
     */
    public static int calcularRecargoNocturno(int salario, double recargo) {
        double valorRecargo = ((double) salario / Constantes.DIAS_DEL_MES) / Constantes.JORNADA_LABORAL_POR_HORA
                * Constantes.INCREMENTO_RECARGO_NOCTURNO;
        return (int) Math.ceil(valorRecargo * recargo);
    }

    /**
     * Calcula el total del subsidio de transporte que le corresponde al
     * trabajador por los dias trabajados
     */
    public int valorDeAuxilioDeTransporte(JCheckBox checkBox) {
        int diasLaborados = validaciones.obtenerDiasLaborados();
        return checkBox.isSelected() ? (Constantes.AUXILIO_DE_TRANSPORTE/Constantes.DIAS_DEL_MES) * diasLaborados: 0;
    }

    /**
     * Calcula el total del subsidio de alimentacion que le corresponde al
     * trabajador por los dias trabajados
     */
    public int valorDeSubsidioDeAlimentacion(JCheckBox checkBox) {
        int diasLaborados = validaciones.obtenerDiasLaborados();
        return checkBox.isSelected() ? (Constantes.SUBSIDIO_DE_ALIMENTACION/Constantes.DIAS_DEL_MES) * diasLaborados : 0;
    }

    /**
     * Calcula el total de devengos, incluyendo salario base, bonificaciones y auxilios.
     * Se usa para determinar el ingreso total antes de descuentos.
     * @return La suma total de los devengos del empleado.
     */
    public int salarioTotalSinDeducciones() {

        int salario = FormatoNumerico.convertirLabelANumero(view.getJlAsignacionBasicaEnPesos());
        int horaExtraDiurna = FormatoNumerico.convertirLabelANumero(view.getJlHoraExtraDiurnaOrdinariaEnPesos());
        int horaDominicalFestiva = FormatoNumerico.convertirLabelANumero(view.getJlHoraDominicalFestivaEnPesos());
        int horaExtraNocturna = FormatoNumerico.convertirLabelANumero(view.getJlHoraExtraNocturnaEnPesos());
        int recargoNocturno = FormatoNumerico.convertirLabelANumero(view.getJlRecargoNocturnoOrdinarioEnPesos());
        int horaExtraDiurnaFest = FormatoNumerico.convertirLabelANumero(view.getJlHoraExtraDomDiurnaEnPesos());
        int horaExtraNoctFest = FormatoNumerico.convertirLabelANumero(view.getJlHoraExtraDomNocturnaEnPesos());
        return salario + horaExtraDiurnaFest + horaDominicalFestiva + horaExtraDiurna + horaExtraNoctFest + recargoNocturno + horaExtraNocturna;
    }

    /**
     * Calcula el total de deducciones aplicadas al salario del empleado.
     * Incluye descuentos por salud, pensión, préstamos y afiliaciones.
     * @return La suma total de las deducciones aplicadas al salario.
     */
    public int salarioAPagar() {
        int subsidioYAuxilio = FormatoNumerico.convertirLabelANumero(view.getJlAuxilioTransporteEnPesos()) + FormatoNumerico.convertirLabelANumero(view.getJlSubsidioDeAlimentacionEnPesos());
        int salarioSinDeducciones = salarioTotalSinDeducciones() + subsidioYAuxilio;
        int deducciones = FormatoNumerico.convertirLabelANumero(view.getJlAportePensionEnPesos()) + FormatoNumerico.convertirLabelANumero(view.getJlAporteSaludEnPesos()) + FormatoNumerico.convertirLabelANumero(view.getJlAporteSindicatoEnPesos()) + FormatoNumerico.convertirLabelANumero(view.getJlPrestamoEnPesos());
        int salarioAPagar = salarioSinDeducciones - deducciones;
        FormatoNumerico.formatearNumero(view.getJlTotalEnPesos(), salarioAPagar);
        return salarioAPagar;
    }
}
