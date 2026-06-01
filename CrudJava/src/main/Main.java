package main;

import GUI.Login; // Importamos la interfaz del login 

public class Main {
    public static void main(String[] args) {
        // Ejecución y encendido de la aplicación [cite: 10]
        Login pantallaLogin = new Login();
        pantallaLogin.setVisible(true); // Hace visible la pantalla de login al iniciar
        pantallaLogin.setLocationRelativeTo(null); // Centra la ventana en el monitor
    }
}