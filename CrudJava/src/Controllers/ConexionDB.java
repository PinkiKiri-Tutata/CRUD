package Controllers;

import java.sql.*; // Importar la librería de SQL

public class ConexionDB {
    Connection conn; // Objeto de conexión
    
    // Credenciales: Ajusta el puerto (3306 o 3307) y tu contraseña de Workbench
    String url = "jdbc:mysql://localhost:3306/tienda"; 
    String user = "root"; 
    String pass = "ADMIN"; // Se agregó tu contraseña aquí

    public Connection Conexion () { 
        try { 
            // Driver adaptado para conector mysql-connector-java-5.1.x
            Class.forName("com.mysql.jdbc.Driver"); 
            conn = DriverManager.getConnection(url, user, pass); 
        } catch (Exception e) { 
            System.out.println("Error de conexión: " + e.getMessage()); 
        }
        return conn; 
    }
}
