package controlador;

import modelo.*;
import vista.*;
import java.util.ArrayList;

public class Coordinador {

    private PersonaDAO dao;
    private Procesos procesos;

    private VentanaRegistro ventanaRegistro;
    private VentanaConsultaIndividual ventanaConsultaIndividual;
    private VentanaConsultarLista ventanaConsultarLista;
    private VentanaAcercaDe ventanaAcercaDe;

    public Coordinador() {
        dao = new PersonaDAO();
        procesos = new Procesos();
    }

    public void registrarPersona(PersonaDTO p) {
        double imc = procesos.calcularIMC(p.getPeso(), p.getEstatura());
        p.setImc(imc);
        dao.registrar(p);
    }

    public String clasificar(double imc) {
        return procesos.clasificarIMC(imc);
    }

    public ArrayList<PersonaDTO> obtenerLista() {
        return dao.getLista();
    }

    public PersonaDTO consultar(int index) {
        return dao.consultar(index);
    }

    public void setVentanaRegistro(VentanaRegistro ventanaRegistro) {
        this.ventanaRegistro = ventanaRegistro;
    }

    public void setVentanaConsultaIndividual(VentanaConsultaIndividual ventanaConsultaIndividual) {
        this.ventanaConsultaIndividual = ventanaConsultaIndividual;
    }

    public void setVentanaConsultarLista(VentanaConsultarLista ventanaConsultarLista) {
        this.ventanaConsultarLista = ventanaConsultarLista;
    }

    public void setVentanaAcercaDe(VentanaAcercaDe ventanaAcercaDe) {
        this.ventanaAcercaDe = ventanaAcercaDe;
    }

    public void mostrarRegistro() {
        ventanaRegistro.setVisible(true);
    }

    public void mostrarLista() {
        ventanaConsultarLista.setVisible(true);
    }

    public void mostrarConsultaIndividual() {
        ventanaConsultaIndividual.setVisible(true);
    }

    public void mostrarAcercaDe() {
        ventanaAcercaDe.setVisible(true);
    }
}