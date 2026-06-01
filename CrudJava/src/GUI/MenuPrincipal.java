package GUI;

import javax.swing.*;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class MenuPrincipal extends JFrame {

    private JPanel panelLateral;
    private JPanel panelCentral; // El lienzo blanco que recibe los sub-paneles
    private JButton btnVerProductos;
    private JButton btnAñadirProducto;

    public MenuPrincipal() {
        setTitle("Panel de Control Principal");
        setSize(800, 500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        // Usamos BorderLayout para dividir la ventana de manera inteligente
        setLayout(new BorderLayout()); 

        // 1. Configurar Panel Lateral Izquierdo
        panelLateral = new JPanel();
        panelLateral.setBackground(Color.DARK_GRAY);
        panelLateral.setLayout(new BoxLayout(panelLateral, BoxLayout.Y_AXIS)); // Botones uno abajo de otro

        btnVerProductos = new JButton("Ver Productos");
        btnAñadirProducto = new JButton("Añadir Producto");

        panelLateral.add(Box.createVerticalStrut(20)); // Espaciador
        panelLateral.add(btnVerProductos);
        panelLateral.add(Box.createVerticalStrut(10));
        panelLateral.add(btnAñadirProducto);

        add(panelLateral, BorderLayout.WEST); // Lo anclamos a la izquierda

        // 2. Configurar Panel Central Derecho
        panelCentral = new JPanel();
        panelCentral.setBackground(Color.WHITE);
        panelCentral.setLayout(new BorderLayout()); 
        
        add(panelCentral, BorderLayout.CENTER); // Ocupa todo el resto de la pantalla

        // 3. Asignar las acciones de intercambio a los botones
        btnVerProductos.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                // Aquí intercambiarías al JPanel de ver productos creado por código
                // mostrarPantalla(new Show_Products());
                System.out.println("Cargando vista de productos...");
            }
        });

        btnAñadirProducto.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                // mostrarPantalla(new Insert_Product());
                System.out.println("Cargando vista de inserción...");
            }
        });
    }

    // El mismo método de intercambio dinámico, ahora escrito de forma manual y nativa
    public void mostrarPantalla(JPanel pantallaNueva) {
        panelCentral.removeAll();
        panelCentral.add(pantallaNueva, BorderLayout.CENTER);
        panelCentral.revalidate();
        panelCentral.repaint();
    }
}