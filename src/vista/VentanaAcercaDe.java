package vista;

import javax.swing.*;

public class VentanaAcercaDe extends JFrame {

    public VentanaAcercaDe() {
        setTitle("Acerca de");
        setSize(350, 250);
        setLayout(null);

        JLabel lblTitulo = new JLabel("Información del Desarrollador");

        JLabel lblNombre = new JLabel("Nombre: Felipe Carvajal");
        JLabel lblPrograma = new JLabel("Programa: Analisis y Desarrollo de Software");
        JLabel lblFecha = new JLabel("Fecha: Abril 2026");
        JLabel lblDesc = new JLabel(
                "<html>Aplicación que permite calcular el IMC<br>usando arquitectura MVC y POO.</html>");

        // POSICIONES
        lblTitulo.setBounds(70, 10, 250, 25);

        lblNombre.setBounds(30, 50, 300, 25);
        lblPrograma.setBounds(30, 80, 300, 25);
        lblFecha.setBounds(30, 110, 300, 25);
        lblDesc.setBounds(30, 140, 300, 50);

        // AGREGAR
        add(lblTitulo);
        add(lblNombre);
        add(lblPrograma);
        add(lblFecha);
        add(lblDesc);
    }
}