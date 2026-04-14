package controlador;

import vista.*;

public class Relaciones {

    public void iniciar() {

        Coordinador c = new Coordinador();

        VentanaPrincipal vp = new VentanaPrincipal();
        VentanaRegistro vr = new VentanaRegistro();
        VentanaConsultaIndividual vci = new VentanaConsultaIndividual();
        VentanaConsultarLista vcl = new VentanaConsultarLista();
        VentanaAcercaDe vac = new VentanaAcercaDe();

        vp.setCoordinador(c);
        vr.setCoordinador(c);
        vci.setCoordinador(c);
        vcl.setCoordinador(c);

        c.setVentanaRegistro(vr);
        c.setVentanaConsultaIndividual(vci);
        c.setVentanaConsultarLista(vcl);
        c.setVentanaAcercaDe(vac);

        vp.setVisible(true);
    }
}