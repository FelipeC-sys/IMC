package vista;

import controlador.Coordinador;
import javax.swing.*;
import java.awt.event.*;

public class VentanaPrincipal extends JFrame implements ActionListener {

    private Coordinador coordinador;

    JButton btnRegistro, btnLista, btnIndividual, btnAcerca;

    public VentanaPrincipal() {
        setTitle("Sistema IMC");
        setSize(300, 270);
        setLayout(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        JLabel lblTitulo = new JLabel("CALCULO IMC");

        btnRegistro = new JButton("Registrar");
        btnLista = new JButton("Consultar Lista");
        btnIndividual = new JButton("Consulta Individual");
        btnAcerca = new JButton("Acerca de");

        lblTitulo.setBounds(90, 10, 200, 25);
        btnRegistro.setBounds(50, 40, 200, 30);
        btnLista.setBounds(50, 80, 200, 30);
        btnIndividual.setBounds(50, 120, 200, 30);
        btnAcerca.setBounds(50, 160, 200, 30);

        add(lblTitulo);
        add(btnRegistro);
        add(btnLista);
        add(btnIndividual);
        add(btnAcerca);

        btnRegistro.addActionListener(this);
        btnLista.addActionListener(this);
        btnIndividual.addActionListener(this);
        btnAcerca.addActionListener(this);
    }

    public void setCoordinador(Coordinador c) {
        this.coordinador = c;
    }

    @Override
    public void actionPerformed(ActionEvent e) {

        if (e.getSource() == btnRegistro) {
            coordinador.mostrarRegistro();

        } else if (e.getSource() == btnLista) {
            coordinador.mostrarLista();

        } else if (e.getSource() == btnIndividual) {
            coordinador.mostrarConsultaIndividual();

        } else if (e.getSource() == btnAcerca) {
            coordinador.mostrarAcercaDe();
        }
    }
}