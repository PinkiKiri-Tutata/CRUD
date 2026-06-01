package DAO;

import javax.swing.JTable;


public interface RequestDAO {
    
    // C - Create: Guardar producto
    void NewProducto(String nombre, String descripcion, int cantidad);
    
    // R - Read: Mostrar productos en la JTable
    void ShowProducto(JTable table);
    
    // U - Update: Modificar producto mediante su ID
    void UpdateProducto(String nombre, String descripcion, int cantidad, int id);
    
    // D - Delete: Eliminar producto mediante su ID
    void DeleteProducto(int id);
    
}
