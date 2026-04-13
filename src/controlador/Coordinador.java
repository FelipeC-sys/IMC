package controlador;

import modelo.*;
import java.util.ArrayList;

public class Coordinador {

    private PersonaDAO dao;
    private Procesos procesos;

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
}