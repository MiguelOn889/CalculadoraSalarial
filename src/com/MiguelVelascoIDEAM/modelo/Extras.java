package com.MiguelVelascoIDEAM.modelo;

import com.MiguelVelascoIDEAM.vista.CalculadoraView;

public class Extras {
    private CalculadoraView view;
    private Validaciones validaciones;


    public Extras(CalculadoraView view, Validaciones validaciones) {
        this.view = view;
        this.validaciones = validaciones;
    }


    /**
     * Calcula el valor de las horas extras trabajadas en domingos o festivos durante la noche.
     * Este tipo de horas tienen una tarifa especial según la legislación laboral.
     * @return Valor total a pagar por estas horas extras.
     */
    public int valorDeHorasExtrasDominicalesOFestivasNocturnas(double horas) {
        int salario = validaciones.obtenerSalario(view.getCmbCargo());
        System.out.println("esto de horas fest noct " + salario);
        int valor = validaciones.generacionDeExtras() ? (int) ((salario / Constantes.DIAS_DEL_MES) / Constantes.JORNADA_LABORAL_POR_HORA * Constantes.VALOR_HORA_EXTRA_DOMINICALES_O_FESTIVAS_NOCTURNAS) : 0;
        System.out.println("este es el valor de la hora " + valor);
        int total = (int) (valor * horas);
        System.out.println("esto se pagaria " + total);
        return total;
    }


    /**
     * Calcula el valor de las horas extras trabajadas en domingos o festivos durante el día.
     * Estas horas tienen un recargo distinto al de las horas nocturnas.
     * @return Valor total a pagar por estas horas extras.
     */
    public int valorDeHorasExtrasDominicalesOFestivasDiurnas(double horas) {
        int salario = validaciones.obtenerSalario(view.getCmbCargo());
        int valor = validaciones.generacionDeExtras() ? (int) ((salario / Constantes.DIAS_DEL_MES) / Constantes.JORNADA_LABORAL_POR_HORA * Constantes.VALOR_HORA_EXTRA_DOMINICALES_O_FESTIVAS_DIURNAS) : 0;
        int total = (int) (valor * horas);
        return total;
    }

    /**
     * Calcula el valor de las horas extras trabajadas en horario nocturno en días laborales.
     * Este cálculo se basa en el salario base y la tarifa establecida.
     * @return Valor total a pagar por horas extras nocturnas en días laborales.
     */
    public int valorDeHorasExtrasNocturnas(double horas) {
        int salario = validaciones.obtenerSalario(view.getCmbCargo());
        int valor = validaciones.generacionDeExtras() ? (int) ((salario / Constantes.DIAS_DEL_MES) / Constantes.JORNADA_LABORAL_POR_HORA * Constantes.VALOR_HORA_EXTRA_NOCTURNAS) : 0;
        int total = (int) (valor * horas);
        return total;
    }


    /**
     * Calcula el valor de las horas extras trabajadas en horario diurno en días laborales.
     * Aplica un recargo menor al de las horas nocturnas.
     * @return Valor total a pagar por estas horas extras.
     */
    public int valorDeHorasExtrasDiurnas(double horas) {
        int salario = validaciones.obtenerSalario(view.getCmbCargo());
        int valor = validaciones.generacionDeExtras() ? (int) ((salario / Constantes.DIAS_DEL_MES) / Constantes.JORNADA_LABORAL_POR_HORA * Constantes.VALOR_HORA_EXTRA_DIURNAS) : 0;
        int total = (int) (valor * horas);
        return total;
    }

    /**
     * Suma todos los valores de las horas extras calculadas.
     * @return Valor total a pagar por todas las horas extras trabajadas.
     * se analiza que solo pueden ser un maximo de 50 horas
     * el orden se hace de acuerdo a las horas extras mas costosas,
     * asegurando asi que se cancela primero las horas festivas nocturnas
     * y por ultimo se dejan las horas extras diurnas
     */
    public void ExtrasACancelar() {

        double horasExtraFestivaNocturna = FormatoNumerico.convertirDecimal(view.getTxtHoraExtraDomNoct(), "Por favor, ingrese un valor correcto en Horas Extras Dominicales o Festivas Nocturnas");
        double horasExtraFestivaDiurna = FormatoNumerico.convertirDecimal(view.getTxtHoraExtraDomDiurna(), "Por favor, ingrese un valor correcto en Horas Extras Dominicales o Festivas Diurnas");
        double horasExtraNocturna = FormatoNumerico.convertirDecimal(view.getTxtHoraExtraNocturna(), "Por favor, ingrese un valor correcto en Horas Extras Nocturnas");
        double horasExtraDiurna = FormatoNumerico.convertirDecimal(view.getTxtHoraExtraDiurna(), "Por favor, ingrese un valor correcto en Horas Extras Diurnas");

        boolean tieneDerechoAExtras = validaciones.generacionDeExtras();
        int limiteExtrasAPagar = Constantes.TOPE_MAXIMO_DE_EXTRAS_A_PAGAR;

        // Variables para almacenar los valores
        double totalHorasAPagar = 0;
        double horasSinPagarFestivaNocturna, horasSinPagarFestivaDiurna, horasSinPagarNocturna, horasSinPagarDiurna;
        double horasAPagarFestivaNocturna = 0, horasAPagarFestivaDiurna = 0, horasAPagarNocturna = 0, horasAPagarDiurna = 0;

        if (tieneDerechoAExtras) {
            double sumaHorasExtras = horasExtraFestivaNocturna + horasExtraFestivaDiurna + horasExtraNocturna + horasExtraDiurna;

            if (sumaHorasExtras <= limiteExtrasAPagar) {
                totalHorasAPagar = sumaHorasExtras;
                horasAPagarFestivaNocturna = horasExtraFestivaNocturna;
                double hEFN = valorDeHorasExtrasDominicalesOFestivasNocturnas(horasAPagarFestivaNocturna);
                FormatoNumerico.formatearNumero(view.getJlHoraExtraDomNocturnaEnPesos(), hEFN);
                FormatoNumerico.formatearNumero(view.getJlNumeroDeHoraExtraDomOFestNoctSinLiquidar(), 0);

                horasAPagarFestivaDiurna = horasExtraFestivaDiurna;
                double hEFD = valorDeHorasExtrasDominicalesOFestivasDiurnas(horasAPagarFestivaDiurna);
                FormatoNumerico.formatearNumero(view.getJlHoraExtraDomDiurnaEnPesos(), hEFD);
                FormatoNumerico.formatearNumero(view.getJlNumeroDeHorasExtrasDomOFestDiurnasSinLiquidar(), 0);

                horasAPagarNocturna = horasExtraNocturna;
                double hEN = valorDeHorasExtrasNocturnas(horasAPagarNocturna);
                FormatoNumerico.formatearNumero(view.getJlHoraExtraNocturnaEnPesos(), hEN);
                FormatoNumerico.formatearNumero(view.getJlNumeroDeHorasExtrasNocturnasSinLiquidar(), 0);


                horasAPagarDiurna = horasExtraDiurna;
                double hED = valorDeHorasExtrasDiurnas(horasAPagarDiurna);
                FormatoNumerico.formatearNumero(view.getJlHoraExtraDiurnaOrdinariaEnPesos(), hED);
                FormatoNumerico.formatearNumero(view.getJlNumeroDeHorasExtrasDiurnaSinLiquidar(), 0);


            } else {
                totalHorasAPagar = limiteExtrasAPagar;

                if (horasExtraFestivaNocturna >= limiteExtrasAPagar) {
                    horasAPagarFestivaNocturna = limiteExtrasAPagar;
                    double hEFN = valorDeHorasExtrasDominicalesOFestivasNocturnas(horasAPagarFestivaNocturna);
                    FormatoNumerico.formatearNumero(view.getJlHoraExtraDomNocturnaEnPesos(), hEFN);

                    horasSinPagarFestivaNocturna = horasExtraFestivaNocturna - limiteExtrasAPagar;
                    FormatoNumerico.formatearNumero(view.getJlNumeroDeHoraExtraDomOFestNoctSinLiquidar(), horasSinPagarFestivaNocturna);

                    horasSinPagarFestivaDiurna = horasExtraFestivaDiurna;
                    FormatoNumerico.formatearNumero(view.getJlHoraExtraDomDiurnaEnPesos(), 0);
                    FormatoNumerico.formatearNumero(view.getJlNumeroDeHorasExtrasDomOFestDiurnasSinLiquidar(), horasSinPagarFestivaDiurna);

                    horasSinPagarNocturna = horasExtraNocturna;
                    FormatoNumerico.formatearNumero(view.getJlHoraExtraNocturnaEnPesos(), 0);
                    FormatoNumerico.formatearNumero(view.getJlNumeroDeHorasExtrasNocturnasSinLiquidar(), horasSinPagarNocturna);

                    horasSinPagarDiurna = horasExtraDiurna;
                    FormatoNumerico.formatearNumero(view.getJlHoraExtraDiurnaOrdinariaEnPesos(), 0);
                    FormatoNumerico.formatearNumero(view.getJlNumeroDeHorasExtrasDiurnaSinLiquidar(), horasSinPagarDiurna);


                } else if (horasExtraFestivaNocturna + horasExtraFestivaDiurna >= limiteExtrasAPagar) {
                    horasAPagarFestivaNocturna = horasExtraFestivaNocturna;
                    double hEFN = valorDeHorasExtrasDominicalesOFestivasNocturnas(horasAPagarFestivaNocturna);
                    FormatoNumerico.formatearNumero(view.getJlHoraExtraDomNocturnaEnPesos(), hEFN);
                    FormatoNumerico.formatearNumero(view.getJlNumeroDeHoraExtraDomOFestNoctSinLiquidar(), 0);

                    horasAPagarFestivaDiurna = limiteExtrasAPagar - horasExtraFestivaNocturna;
                    double hEFD = valorDeHorasExtrasDominicalesOFestivasDiurnas(horasAPagarFestivaDiurna);
                    FormatoNumerico.formatearNumero(view.getJlHoraExtraDomDiurnaEnPesos(), hEFD);

                    horasSinPagarFestivaDiurna = horasExtraFestivaDiurna - horasAPagarFestivaDiurna;
                    FormatoNumerico.formatearNumero(view.getJlNumeroDeHorasExtrasDomOFestDiurnasSinLiquidar(), horasSinPagarFestivaDiurna);

                    horasSinPagarNocturna = horasExtraNocturna;
                    FormatoNumerico.formatearNumero(view.getJlHoraExtraNocturnaEnPesos(), 0);
                    FormatoNumerico.formatearNumero(view.getJlNumeroDeHorasExtrasNocturnasSinLiquidar(), horasSinPagarNocturna);

                    horasSinPagarDiurna = horasExtraDiurna;
                    FormatoNumerico.formatearNumero(view.getJlHoraExtraDiurnaOrdinariaEnPesos(), 0);
                    FormatoNumerico.formatearNumero(view.getJlNumeroDeHorasExtrasDiurnaSinLiquidar(), horasSinPagarDiurna);


                } else if (horasExtraFestivaNocturna + horasExtraFestivaDiurna + horasExtraNocturna >= limiteExtrasAPagar) {
                    horasAPagarFestivaNocturna = horasExtraFestivaNocturna;
                    double hEFN = valorDeHorasExtrasDominicalesOFestivasNocturnas(horasAPagarFestivaNocturna);
                    FormatoNumerico.formatearNumero(view.getJlHoraExtraDomNocturnaEnPesos(), hEFN);
                    FormatoNumerico.formatearNumero(view.getJlNumeroDeHoraExtraDomOFestNoctSinLiquidar(), 0);


                    horasAPagarFestivaDiurna = horasExtraFestivaDiurna;
                    double hEFD = valorDeHorasExtrasDominicalesOFestivasDiurnas(horasAPagarFestivaDiurna);
                    FormatoNumerico.formatearNumero(view.getJlHoraExtraDomDiurnaEnPesos(), hEFD);
                    FormatoNumerico.formatearNumero(view.getJlNumeroDeHorasExtrasDomOFestDiurnasSinLiquidar(), 0);


                    horasAPagarNocturna = limiteExtrasAPagar - horasExtraFestivaNocturna - horasExtraFestivaDiurna;
                    double hEN = valorDeHorasExtrasNocturnas(horasAPagarNocturna);
                    FormatoNumerico.formatearNumero(view.getJlHoraExtraNocturnaEnPesos(), hEN);

                    horasSinPagarNocturna = horasExtraNocturna - horasAPagarNocturna;
                    FormatoNumerico.formatearNumero(view.getJlNumeroDeHorasExtrasNocturnasSinLiquidar(), horasSinPagarNocturna);

                    horasSinPagarDiurna = horasExtraDiurna;
                    FormatoNumerico.formatearNumero(view.getJlHoraExtraDiurnaOrdinariaEnPesos(), 0);
                    FormatoNumerico.formatearNumero(view.getJlNumeroDeHorasExtrasDiurnaSinLiquidar(), horasSinPagarDiurna);
                } else {
                    horasAPagarFestivaNocturna = horasExtraFestivaNocturna;
                    double hEFN = valorDeHorasExtrasDominicalesOFestivasNocturnas(horasAPagarFestivaNocturna);
                    FormatoNumerico.formatearNumero(view.getJlHoraExtraDomNocturnaEnPesos(), hEFN);
                    FormatoNumerico.formatearNumero(view.getJlNumeroDeHorasExtrasNocturnasSinLiquidar(), 0);


                    horasAPagarFestivaDiurna = horasExtraFestivaDiurna;
                    double hEFD = valorDeHorasExtrasDominicalesOFestivasDiurnas(horasAPagarFestivaDiurna);
                    FormatoNumerico.formatearNumero(view.getJlHoraExtraDomDiurnaEnPesos(), hEFD);
                    FormatoNumerico.formatearNumero(view.getJlNumeroDeHorasExtrasDomOFestDiurnasSinLiquidar(), 0);


                    horasAPagarNocturna = horasExtraNocturna;
                    double hEN = valorDeHorasExtrasNocturnas(horasAPagarNocturna);
                    FormatoNumerico.formatearNumero(view.getJlHoraExtraNocturnaEnPesos(), hEN);
                    FormatoNumerico.formatearNumero(view.getJlNumeroDeHorasExtrasNocturnasSinLiquidar(), 0);


                    horasAPagarDiurna = limiteExtrasAPagar - horasExtraFestivaNocturna - horasExtraFestivaDiurna - horasExtraNocturna;
                    double hED = valorDeHorasExtrasDiurnas(horasAPagarDiurna);
                    FormatoNumerico.formatearNumero(view.getJlHoraExtraDiurnaOrdinariaEnPesos(), hED);

                    horasSinPagarDiurna = horasExtraDiurna - horasAPagarDiurna;
                    FormatoNumerico.formatearNumero(view.getJlNumeroDeHorasExtrasDiurnaSinLiquidar(), horasSinPagarDiurna);
                }
            }
        } else {

            FormatoNumerico.formatearNumero(view.getJlHoraExtraDomNocturnaEnPesos(), 0);
            FormatoNumerico.formatearNumero(view.getJlHoraExtraDomDiurnaEnPesos(), 0);
            FormatoNumerico.formatearNumero(view.getJlHoraExtraNocturnaEnPesos(), 0);
            FormatoNumerico.formatearNumero(view.getJlHoraExtraDiurnaOrdinariaEnPesos(), 0);

            FormatoNumerico.formatearNumero(view.getJlNumeroDeHoraExtraDomOFestNoctSinLiquidar(), horasExtraFestivaNocturna);
            FormatoNumerico.formatearNumero(view.getJlNumeroDeHorasExtrasDomOFestDiurnasSinLiquidar(), horasExtraFestivaDiurna);
            FormatoNumerico.formatearNumero(view.getJlNumeroDeHorasExtrasNocturnasSinLiquidar(), horasExtraNocturna);
            FormatoNumerico.formatearNumero(view.getJlNumeroDeHorasExtrasDiurnaSinLiquidar(), horasExtraDiurna);
        }
    }
}
