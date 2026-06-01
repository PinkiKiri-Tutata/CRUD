package Controllers;

import DAO.RequestDAO;
import java.sql.*;
import javax.swing.JTable;
import javax.swing.table.DefaultTableModel; // Para manipular las filas y columnas de la JTable
import javax.swing.table.TableRowSorter; // Para permitir ordenar la tabla visualmente
import javax.swing.table.TableModel;

public class DB_Peticiones implements RequestDAO {
    
    // Instanciamos y abrimos la conexión global utilizando nuestra clase ConexionDB
    ConexionDB objetoConexion = new ConexionDB(); 
    Connection connects = objetoConexion.Conexion();

    // ==========================================
    // 1. CREATE: Añadir un nuevo producto
    // ==========================================
    @Override
    public void NewProducto(String nombre, String descripcion, int cantidad) {
        try {
            String sql = "INSERT INTO productos (Nombre_Producto, Descripcion_Producto, Cantidad) VALUES (?, ?, ?);";
            PreparedStatement ps = connects.prepareStatement(sql);
            ps.setString(1, nombre);
            ps.setString(2, descripcion);
            ps.setInt(3, cantidad);
            ps.executeUpdate();
            System.out.println("El producto se ha añadido correctamente al inventario.");
        } catch (SQLException e) {
            System.out.println("Ha ocurrido un error en NewProducto: " + e.getMessage());
        }
    }

    // ==========================================
    // 2. READ: Cargar y mostrar datos en la tabla
    // ==========================================
    @Override
    public void ShowProducto(JTable table) {
        DefaultTableModel model = new DefaultTableModel();
        TableRowSorter<TableModel> orderTable = new TableRowSorter<TableModel>(model);
        table.setRowSorter(orderTable);
        
        String sql = "SELECT * FROM productos;";
        
        // Configurar las cabeceras de la tabla visual
        model.addColumn("ID");
        model.addColumn("Producto");
        model.addColumn("Descripción");
        model.addColumn("Cantidad");
        table.setModel(model);
        
        String[] data = new String[4];
        Statement st;
        try {
            st = connects.createStatement();
            ResultSet rs = st.executeQuery(sql);
            
            while (rs.next()) {
                data[0] = rs.getString(1); // ID_Producto
                data[1] = rs.getString(2); // Nombre_Producto
                data[2] = rs.getString(3); // Descripcion_Producto
                data[3] = rs.getString(4); // Cantidad
                model.addRow(data);
            }
        } catch (SQLException e) {
            System.out.println("Ha ocurrido un error en ShowProducto: " + e.getMessage());
        }
    }

    // ==========================================
    // 3. UPDATE: Actualizar los datos de un producto
    // ==========================================
    @Override
    public void UpdateProducto(String nombre, String descripcion, int cantidad, int id) {
        try {
            String sql = "UPDATE productos SET Nombre_Producto = ?, Descripcion_Producto = ?, Cantidad = ? WHERE ID_Producto = ?;";
            PreparedStatement ps = connects.prepareStatement(sql);
            ps.setString(1, nombre);
            ps.setString(2, descripcion);
            ps.setInt(3, cantidad);
            ps.setInt(4, id);
            ps.executeUpdate();
            System.out.println("El producto se ha modificado correctamente.");
        } catch (SQLException e) {
            System.out.println("Ha ocurrido un error en UpdateProducto: " + e.getMessage());
        }
    }

    // ==========================================
    // 4. DELETE: Borrar un registro físico
    // ==========================================
    @Override
    public void DeleteProducto(int id) {
        try {
            String sql = "DELETE FROM productos WHERE ID_Producto = ?;";
            PreparedStatement ps = connects.prepareStatement(sql);
            ps.setInt(1, id);
            ps.executeUpdate();
            System.out.println("El producto se ha eliminado correctamente.");
        } catch (SQLException e) {
            System.out.println("Ha ocurrido un error en DeleteProducto: " + e.getMessage());
        }
    }
}
