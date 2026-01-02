package com.MiguelVelascoIDEAM.vista;

import javax.swing.*;

public class CalculadoraView {
    private JPanel mainPanel;
    private JComboBox cmbCargo;
    private JTextField txtHoraExtraDomNoct;
    private JTextField txtHoraExtraDomDiurna;
    private JTextField txtHoraExtraNocturna;
    private JTextField txtHoraDominicalOFestiva;
    private JTextField txtRecargoNocturno;
    private JCheckBox cbAuxilioDeTransporte;
    private JCheckBox cbSubsidioDeAlimentacion;
    private JTextField txtPrestamos;
    private JCheckBox cbAfiliadoASindicato;
    private JCheckBox cbAporteSalud;
    private JCheckBox cbAportePension;
    private JLabel jlCargo;
    private JLabel jlDiasLaborados;
    private JLabel jlHoraDominical;
    private JLabel jlRecargoNocturno;
    private JLabel jlDescuentos;
    private JLabel jlHoraExtraDomSinLiquidar;
    private JLabel jlNumeroDeHoraExtraDomOFestNoctSinLiquidar;
    private JLabel jlHoraExtraDomDiurSinLiquidar;
    private JLabel jlNumeroDeHorasExtrasDomOFestDiurnasSinLiquidar;
    private JLabel jlHoraExtraNocturnaSinLiquidar;
    private JLabel jlHoraExtraDiurnaSinLiquidar;
    private JLabel jlNumeroDeHorasExtrasNocturnasSinLiquidar;
    private JLabel jlNumeroDeHorasExtrasDiurnaSinLiquidar;
    private JLabel jlBienvenido;
    private JLabel jlHoraExtraDomNoct;
    private JLabel jlHoraExtraDomDiurna;
    private JLabel jlHoraExtraNocturna;
    private JLabel jlHoraExtraDiurna;
    private JTextField txtHoraExtraDiurna;
    private JLabel jlAuxilioTransporte;
    private JLabel jlAsignacion;
    private JLabel jlHoraExtradiurnOrdinariaAPagar;
    private JLabel jlSubsidioDeAlimentacionAPagar;
    private JLabel jlHoraDominicalAPagar;
    private JLabel jlHoraExtraNocturnaAPagar;
    private JLabel jlRecargoNocturnoOrdinarioAPagar;
    private JLabel jlHoraExtraDomDiurnaAPagar;
    private JLabel jlHoraExtraDomNocturnaAPagar;
    private JLabel jlAporteSaludAPagar;
    private JLabel jlAportePensionAPagar;
    private JLabel jlSindicatoAPagar;
    private JLabel jlPrestamoAPagar;
    private JLabel jlTotalAPagar;
    private JLabel jlAsignacionBasicaEnPesos;
    private JLabel jlAuxilioTransporteEnPesos;
    private JLabel jlHoraExtraDiurnaOrdinariaEnPesos;
    private JLabel jlSubsidioDeAlimentacionEnPesos;
    private JLabel jlHoraDominicalFestivaEnPesos;
    private JLabel jlHoraExtraNocturnaEnPesos;
    private JLabel jlRecargoNocturnoOrdinarioEnPesos;
    private JLabel jlHoraExtraDomDiurnaEnPesos;
    private JLabel jlHoraExtraDomNocturnaEnPesos;
    private JLabel jlAporteSaludEnPesos;
    private JLabel jlAportePensionEnPesos;
    private JLabel jlAporteSindicatoEnPesos;
    private JLabel jlPrestamoEnPesos;
    private JLabel jlTotalEnPesos;
    private JButton btnLimpiar;
    private JButton btnCalcular;
    private JFormattedTextField ftxtDiasLaborados;
    private JLabel jlCreditos;

    public CalculadoraView() {
    }


    //metodo para obtener el index del comboBox
    public int getCmbCargoIndex() {
        return cmbCargo.getSelectedIndex();
    }

    //metodo para obtener el string del comboBox
    public String getCmbCargoItem() {
        return cmbCargo.getSelectedItem().toString();
    }

    //metodo para obtener el panel o la ventana
    public JPanel getMainPanel() {
        return mainPanel;
    }


    public JComboBox getCmbCargo() {
        return cmbCargo;
    }


    public JTextField getTxtHoraExtraDomNoct() {
        return txtHoraExtraDomNoct;
    }

    public JTextField getTxtHoraExtraDomDiurna() {
        return txtHoraExtraDomDiurna;
    }

    public JTextField getTxtHoraExtraNocturna() {
        return txtHoraExtraNocturna;
    }

    public JTextField getTxtHoraDominicalOFestiva() {
        return txtHoraDominicalOFestiva;
    }

    public JTextField getTxtRecargoNocturno() {
        return txtRecargoNocturno;
    }

    public JCheckBox getCbAuxilioDeTransporte() {
        return cbAuxilioDeTransporte;
    }

    public JCheckBox getCbSubsidioDeAlimentacion() {
        return cbSubsidioDeAlimentacion;
    }

    public JTextField getTxtPrestamos() {
        return txtPrestamos;
    }

    public JCheckBox getCbAfiliadoASindicato() {
        return cbAfiliadoASindicato;
    }

    public JCheckBox getCbAporteSalud() {
        return cbAporteSalud;
    }

    public JCheckBox getCbAportePension() {
        return cbAportePension;
    }

    public JButton getBtnLimpiar() {
        return btnLimpiar;
    }

    public JButton getBtnCalcular() {
        return btnCalcular;
    }

    public JFormattedTextField getFtxtDiasLaborados() {
        return ftxtDiasLaborados;
    }

    public JLabel getJlCargo() {
        return jlCargo;
    }

    public JLabel getJlAportePensionEnPesos() {
        return jlAportePensionEnPesos;
    }

    public JLabel getJlAporteSaludEnPesos() {
        return jlAporteSaludEnPesos;
    }

    public JLabel getJlHoraExtraDomNocturnaEnPesos() {
        return jlHoraExtraDomNocturnaEnPesos;
    }

    public JLabel getJlHoraExtraDomDiurnaEnPesos() {
        return jlHoraExtraDomDiurnaEnPesos;
    }

    public JLabel getJlRecargoNocturnoOrdinarioEnPesos() {
        return jlRecargoNocturnoOrdinarioEnPesos;
    }

    public JLabel getJlHoraDominicalFestivaEnPesos() {
        return jlHoraDominicalFestivaEnPesos;
    }

    public JLabel getJlHoraExtraNocturnaEnPesos() {
        return jlHoraExtraNocturnaEnPesos;
    }

    public JLabel getJlSubsidioDeAlimentacionEnPesos() {
        return jlSubsidioDeAlimentacionEnPesos;
    }

    public JLabel getJlHoraExtraDiurnaOrdinariaEnPesos() {
        return jlHoraExtraDiurnaOrdinariaEnPesos;
    }

    public JLabel getJlAsignacionBasicaEnPesos() {
        return jlAsignacionBasicaEnPesos;
    }

    public JLabel getJlAuxilioTransporteEnPesos() {
        return jlAuxilioTransporteEnPesos;
    }

    public JLabel getJlAporteSindicatoEnPesos() {
        return jlAporteSindicatoEnPesos;
    }

    public JLabel getJlPrestamoEnPesos() {
        return jlPrestamoEnPesos;
    }

    public JLabel getJlTotalEnPesos() {
        return jlTotalEnPesos;
    }

    public JTextField getTxtHoraExtraDiurna() {
        return txtHoraExtraDiurna;
    }

    public JLabel getJlNumeroDeHoraExtraDomOFestNoctSinLiquidar() {
        return jlNumeroDeHoraExtraDomOFestNoctSinLiquidar;
    }

    public JLabel getJlNumeroDeHorasExtrasDomOFestDiurnasSinLiquidar() {
        return jlNumeroDeHorasExtrasDomOFestDiurnasSinLiquidar;
    }

    public JLabel getJlNumeroDeHorasExtrasNocturnasSinLiquidar() {
        return jlNumeroDeHorasExtrasNocturnasSinLiquidar;
    }

    public JLabel getJlNumeroDeHorasExtrasDiurnaSinLiquidar() {
        return jlNumeroDeHorasExtrasDiurnaSinLiquidar;
    }

    public JLabel getJlCreditos() {
        return jlCreditos;
    }
}



