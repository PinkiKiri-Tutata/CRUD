package GUI;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.*;
import Controllers.ConexionDB;

// Convertimos esta clase normal en una ventana usando 'extends JFrame'
public class Login extends JFrame {
    
    // Declaramos los componentes como variables de la clase
    private JTextField txtUsuario;
    private JPasswordField txtContrasena;
    private JButton btnIngresar;
    private JLabel lblUsuario, lblContrasena;

    // Constructor: Aquí configuramos y dibujamos todo manualmente
    public Login() {
        // 1. Configuración básica de la ventana
        setTitle("Acceso al Sistema");
        setSize(350, 250);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null); // Centra la ventana
        setLayout(null); // Nos permite posicionar componentes usando coordenadas (X, Y)

        // 2. Crear y posicionar los componentes (X, Y, Ancho, Alto)
        lblUsuario = new JLabel("Usuario:");
        lblUsuario.setBounds(40, 40, 80, 25);
        add(lblUsuario);

        txtUsuario = new JTextField();
        txtUsuario.setBounds(130, 40, 150, 25);
        add(txtUsuario);

        lblContrasena = new JLabel("Contraseña:");
        lblContrasena.setBounds(40, 90, 80, 25);
        add(lblContrasena);

        txtContrasena = new JPasswordField();
        txtContrasena.setBounds(130, 90, 150, 25);
        add(txtContrasena);

        btnIngresar = new JButton("Ingresar");
        btnIngresar.setBounds(110, 150, 110, 30);
        add(btnIngresar);

        // 3. Programar la acción del botón manualmente (Listener)
        btnIngresar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                validarAcceso();
            }
        });
    }

    // Lógica del botón de entrada
    private void validarAcceso() {
        String usuario = txtUsuario.getText();
        String contrasena = new String(txtContrasena.getPassword());

        if (usuario.isEmpty() || contrasena.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Campos vacíos.");
            return;
        }

        ConexionDB miconexion = new ConexionDB();
        Connection con = miconexion.Conexion();
        String sql = "SELECT ID_Rol FROM usuarios WHERE Nombre = ? AND Contrasena = ?;";

        try {
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, usuario);
            ps.setString(2, contrasena);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                JOptionPane.showMessageDialog(this, "¡Bienvenido!");
                
                // Abrimos el Menú por código y cerramos este Login
                MenuPrincipal menu = new MenuPrincipal();
                menu.setVisible(true);
                
                this.dispose(); 
            } else {
                JOptionPane.showMessageDialog(this, "Datos incorrectos.");
            }
            con.close();
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(this, "Error: " + ex.getMessage());
        }
    }
}