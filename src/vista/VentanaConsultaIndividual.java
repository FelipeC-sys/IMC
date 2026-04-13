package vista;

import controlador.Coordinador;
import modelo.PersonaDTO;
import javax.swing.*;

public class VentanaConsultaIndividual extends JFrame {

    private Coordinador coordinador;

    private JTextField txtIndex;
    private JLabel lblNombre, lblEdad, lblIMC, lblClasificacion;

    public VentanaConsultaIndividual() {
        setTitle("Consulta Individual");
        setSize(350,300);
        setLayout(null);

        JLabel lblTitulo = new JLabel("Índice de registro:");
        txtIndex = new JTextField();

        JButton btnConsultar = new JButton("Consultar");

        lblNombre = new JLabel("Nombre: ");
        lblEdad = new JLabel("Edad: ");
        lblIMC = new JLabel("IMC: ");
        lblClasificacion = new JLabel("Clasificación: ");

        // POSICIONES
        lblTitulo.setBounds(30,20,150,25);
        txtIndex.setBounds(180,20,100,25);
        btnConsultar.setBounds(100,60,120,30);

        lblNombre.setBounds(30,110,300,25);
        lblEdad.setBounds(30,140,300,25);
        lblIMC.setBounds(30,170,300,25);
        lblClasificacion.setBounds(30,200,300,25);

        // AGREGAR
        add(lblTitulo);
        add(txtIndex);
        add(btnConsultar);

        add(lblNombre);
        add(lblEdad);
        add(lblIMC);
        add(lblClasificacion);

        btnConsultar.addActionListener(e -> consultar());
    }

    private void consultar() {
        try {
            int index = Integer.parseInt(txtIndex.getText());
            PersonaDTO p = coordinador.consultar(index);

            if (p != null) {
                lblNombre.setText("Nombre: " + p.getNombre());
                lblEdad.setText("Edad: " + p.getEdad());
                lblIMC.setText("IMC: " + p.getImc());
                lblClasificacion.setText("Clasificación: " + coordinador.clasificar(p.getImc()));
            } else {
                JOptionPane.showMessageDialog(this, "No existe registro");
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error en datos");
        }
    }

    public void setCoordinador(Coordinador c) {
        this.coordinador = c;
    }
}