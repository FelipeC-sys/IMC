package vista;

import controlador.Coordinador;
import modelo.PersonaDTO;
import javax.swing.*;
import java.awt.*;

public class VentanaRegistro extends JFrame {

    private JTextField txtNombre, txtEdad, txtPeso, txtEstatura;
    private Coordinador coordinador;

    public VentanaRegistro() {
        setTitle("Registro");
        setSize(350,300);
        setLocationRelativeTo(null); // centrar ventana

        Font fuente = new Font("Segoe UI", Font.PLAIN, 14);

        JPanel panel = new JPanel(new GridLayout(5,2,10,10));
        panel.setBorder(BorderFactory.createEmptyBorder(20,20,20,20));

        txtNombre = new JTextField();
        txtEdad = new JTextField();
        txtPeso = new JTextField();
        txtEstatura = new JTextField();

        JButton btnGuardar = new JButton("Guardar");

        btnGuardar.setBackground(new Color(52,152,219));
        btnGuardar.setForeground(Color.WHITE);
        btnGuardar.setFocusPainted(false);

        // Labels
        panel.add(new JLabel("Nombre:")).setFont(fuente);
        panel.add(txtNombre);

        panel.add(new JLabel("Edad:")).setFont(fuente);
        panel.add(txtEdad);

        panel.add(new JLabel("Peso (kg):")).setFont(fuente);
        panel.add(txtPeso);

        panel.add(new JLabel("Estatura (m):")).setFont(fuente);
        panel.add(txtEstatura);

        panel.add(new JLabel());
        panel.add(btnGuardar);

        add(panel);

        btnGuardar.addActionListener(e -> guardar());
    }

    private void guardar() {
        try {
            PersonaDTO p = new PersonaDTO();

            p.setNombre(txtNombre.getText());
            p.setEdad(Integer.parseInt(txtEdad.getText()));
            p.setPeso(Double.parseDouble(txtPeso.getText()));
            p.setEstatura(Double.parseDouble(txtEstatura.getText()));

            coordinador.registrarPersona(p);

            JOptionPane.showMessageDialog(this, "Registrado correctamente");

        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error en datos");
        }
    }

    public void setCoordinador(Coordinador c) {
        this.coordinador = c;
    }
}