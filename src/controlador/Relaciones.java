package controlador;

import vista.*;

public class Relaciones {

    public void iniciar() {

        Coordinador Coordinador = new Coordinador();

        VentanaPrincipal ventanaPrinciapPrincipal = new VentanaPrincipal();
        VentanaRegistro ventanaRegistro = new VentanaRegistro();
        VentanaConsultaIndividual VentanaConsultaIndividual = new VentanaConsultaIndividual();
        VentanaConsultarLista VentanaConsultarLista = new VentanaConsultarLista();
        VentanaAcercaDe VentanaAcercaDe = new VentanaAcercaDe();

        ventanaRegistro.setCoordinador(Coordinador);
        VentanaConsultaIndividual.setCoordinador(Coordinador);
        VentanaConsultarLista.setCoordinador(Coordinador);

        ventanaPrinciapPrincipal.setVentanas(ventanaRegistro, VentanaConsultaIndividual, VentanaConsultarLista,
                VentanaAcercaDe);

        ventanaPrinciapPrincipal.setVisible(true);
    }
}