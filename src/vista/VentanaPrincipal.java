package vista;

import javax.swing.*;

public class VentanaPrincipal extends JFrame {

    private VentanaRegistro vr;
    private VentanaConsultaIndividual vci;
    private VentanaConsultarLista vcl;
    private VentanaAcercaDe vac;

    public VentanaPrincipal() {
        setTitle("Sistema IMC");
        setSize(300, 270);
        setLayout(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        JLabel lblTitulo = new JLabel("CALCULO IMC");

        JButton btnRegistro = new JButton("Registrar");
        JButton btnLista = new JButton("Consultar Lista");
        JButton btnIndividual = new JButton("Consulta Individual");

lblTitulo.setBounds(110, 10, 200, 25);
        btnRegistro.setBounds(50, 40, 200, 30);
        btnLista.setBounds(50, 80, 200, 30);
        btnIndividual.setBounds(50, 120, 200, 30);

        add(lblTitulo);
        add(btnRegistro);
        add(btnLista);
        add(btnIndividual);

        btnRegistro.addActionListener(e -> vr.setVisible(true));
        btnLista.addActionListener(e -> vcl.setVisible(true));
        btnIndividual.addActionListener(e -> vci.setVisible(true));

        JButton btnAcerca = new JButton("Acerca de");
        btnAcerca.setBounds(50, 160, 200, 30);
        add(btnAcerca);

        btnAcerca.addActionListener(e -> vac.setVisible(true));
    }

public void setVentanas(VentanaRegistro vr, VentanaConsultaIndividual vci,
                        VentanaConsultarLista vcl, VentanaAcercaDe vac) {
    this.vr = vr;
    this.vci = vci;
    this.vcl = vcl;
    this.vac = vac;
}}