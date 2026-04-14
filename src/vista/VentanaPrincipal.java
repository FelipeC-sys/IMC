package vista;

import javax.swing.*;
import java.awt.event.*;

public class VentanaPrincipal extends JFrame implements ActionListener {

    private VentanaRegistro ventanaRegistro;
    private VentanaConsultaIndividual ventanaConsultaIndividual;
    private VentanaConsultarLista ventanaConsultarLista;
    private VentanaAcercaDe ventanaAcercaDe;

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

    public void setVentanas(VentanaRegistro ventanaRegistro, VentanaConsultaIndividual ventanaConsultaIndividual,
            VentanaConsultarLista ventanaConsultarLista, VentanaAcercaDe ventanaAcercaDe) {
        this.ventanaRegistro = ventanaRegistro;
        this.ventanaConsultaIndividual = ventanaConsultaIndividual;
        this.ventanaConsultarLista = ventanaConsultarLista;
        this.ventanaAcercaDe = ventanaAcercaDe;
    }

    @Override
    public void actionPerformed(ActionEvent e) {

        if (e.getSource() == btnRegistro) {
            ventanaRegistro.setVisible(true);

        } else if (e.getSource() == btnLista) {
            ventanaConsultarLista.setVisible(true);

        } else if (e.getSource() == btnIndividual) {
            ventanaConsultaIndividual.setVisible(true);

        } else if (e.getSource() == btnAcerca) {
            ventanaAcercaDe.setVisible(true);
        }
    }
}