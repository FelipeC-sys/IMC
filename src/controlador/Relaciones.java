package controlador;

import vista.*;

public class Relaciones {

    public void iniciar() {

        Coordinador c = new Coordinador();

        VentanaAcercaDe vac = new VentanaAcercaDe();
        VentanaPrincipal vp = new VentanaPrincipal();
        VentanaRegistro vr = new VentanaRegistro();
        VentanaConsultaIndividual vci = new VentanaConsultaIndividual();
        VentanaConsultarLista vcl = new VentanaConsultarLista();

        vr.setCoordinador(c);
        vci.setCoordinador(c);
        vcl.setCoordinador(c);

        vp.setVentanas(vr, vci, vcl, vac);
        vp.setVisible(true);
    }
}