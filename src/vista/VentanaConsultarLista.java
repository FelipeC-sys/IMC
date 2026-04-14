package vista;

import controlador.Coordinador;
import modelo.PersonaDTO;
import javax.swing.*;
import java.util.ArrayList;

public class VentanaConsultarLista extends JFrame {

    private Coordinador coordinador;
    private JTextArea area;

    public VentanaConsultarLista() {
        setTitle("Lista de Registros");
        setSize(400, 400);
        setLayout(null);

        JLabel lblTitulo = new JLabel("Lista de Personas Registradas");

        area = new JTextArea();
        JScrollPane scroll = new JScrollPane(area);

        JButton btnMostrar = new JButton("Mostrar Lista");

        JButton btnCerrar = new JButton("Cerrar");
        btnCerrar.addActionListener(e -> dispose());

        lblTitulo.setBounds(90, 10, 250, 25);
        scroll.setBounds(30, 40, 320, 200);
        btnMostrar.setBounds(120, 250, 150, 30);
        btnCerrar.setBounds(120, 290, 150, 30);

        add(lblTitulo);
        add(scroll);
        add(btnMostrar);
        add(btnCerrar);

        btnMostrar.addActionListener(e -> mostrar());
    }

    private void mostrar() {
        ArrayList<PersonaDTO> lista = coordinador.obtenerLista();

        area.setText("");

        for (int i = 0; i < lista.size(); i++) {
            PersonaDTO p = lista.get(i);

            area.append("[" + i + "] " +
                    p.getNombre() +
                    " | Edad: " + p.getEdad() +
                    " | IMC: " + p.getImc() +
                    " | " + coordinador.clasificar(p.getImc()) + "\n");
        }
    }

    public void setCoordinador(Coordinador c) {
        this.coordinador = c;
    }
}