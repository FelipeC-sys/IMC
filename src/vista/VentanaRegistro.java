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
        setSize(400, 300);
        setLocationRelativeTo(null);
        setResizable(false);

        JPanel panel = new JPanel(new BorderLayout(10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        JPanel panelCampos = new JPanel(new GridLayout(4, 2, 10, 10));

        txtNombre = new JTextField();
        txtEdad = new JTextField();
        txtPeso = new JTextField();
        txtEstatura = new JTextField();

        panelCampos.add(new JLabel("Nombre:"));
        panelCampos.add(txtNombre);

        panelCampos.add(new JLabel("Edad:"));
        panelCampos.add(txtEdad);

        panelCampos.add(new JLabel("Peso (kg):"));
        panelCampos.add(txtPeso);

        panelCampos.add(new JLabel("Estatura (m):"));
        panelCampos.add(txtEstatura);

        JPanel panelBotones = new JPanel(new GridLayout(1, 3, 10, 0));

        JButton btnGuardar = new JButton("Guardar");
        JButton btnLimpiar = new JButton("Limpiar");
        JButton btnCerrar = new JButton("Cerrar");

        btnGuardar.setBackground(new Color(52, 152, 219));
        btnGuardar.setForeground(Color.WHITE);
        btnGuardar.setFocusPainted(false);

        btnLimpiar.setBackground(new Color(241, 196, 15));
        btnCerrar.setBackground(new Color(231, 76, 60));
        btnCerrar.setForeground(Color.WHITE);

        panelBotones.add(btnGuardar);
        panelBotones.add(btnLimpiar);
        panelBotones.add(btnCerrar);

        panel.add(panelCampos, BorderLayout.CENTER);
        panel.add(panelBotones, BorderLayout.SOUTH);

        add(panel);

        btnGuardar.addActionListener(e -> guardar());
        btnLimpiar.addActionListener(e -> limpiar());
        btnCerrar.addActionListener(e -> dispose());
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

    private void limpiar() {
        txtNombre.setText("");
        txtEdad.setText("");
        txtPeso.setText("");
        txtEstatura.setText("");
    }

    public void setCoordinador(Coordinador c) {
        this.coordinador = c;
    }
}