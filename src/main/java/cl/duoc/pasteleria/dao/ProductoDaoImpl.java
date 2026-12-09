package cl.duoc.pasteleria.dao;

import cl.duoc.pasteleria.database.DatabaseConnection;
import cl.duoc.pasteleria.model.Cliente;
import cl.duoc.pasteleria.model.Cupcake;
import cl.duoc.pasteleria.model.Producto;
import cl.duoc.pasteleria.model.Torta;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class ProductoDaoImpl implements ProductoDao {
    @Override
    public List<Producto> obtenerTodos() throws PersistenciaException {
        List<Producto> listaProducto = new ArrayList<>();

        String sql = "SELECT p.*, c.nombreCompleto, c.telefono FROM producto p JOIN cliente c" +
                "ON p.rut_cliente = c.rut";

        try (Connection con = DatabaseConnection.getConnection();
            PreparedStatement ps = con.prepareStatement(sql);
            ResultSet rs = ps.executeQuery()) {
            int tipo;
            while (rs.next()) {
                tipo = rs.getInt("id_tipo");
                Cliente cliente = new Cliente(
                        rs.getString("rut_cliente"),
                        rs.getString("nombreCompleto"),
                        rs.getString("telefono")
                );
                if (tipo == 1) {
                    listaProducto.add(new Torta(
                            rs.getString("codigo"),
                            rs.getString("nombre"),
                            rs.getInt("cantidad"),
                            rs.getDouble("precioBase"),
                            cliente,
                            rs.getString("relleno"),
                            rs.getString("masa")
                    ));
                }
                else if (tipo == 2) {
                    listaProducto.add(new Cupcake(
                            rs.getString("codigo"),
                            rs.getString("nombre"),
                            rs.getInt("cantidad"),
                            rs.getDouble("precioBase"),
                            cliente,
                            rs.getString("cobertura"),
                            rs.getBoolean("conCajaRegalo")
                    ));
                }
            }
        } catch (SQLException e) {
            throw new PersistenciaException("Error al listar los productos de la base de datos.", e);

        }
        return listaProducto;
        
    }

    @Override
    public void insertar(Producto producto) throws PersistenciaException {

    }

    @Override
    public void actualizar(Producto producto) throws PersistenciaException {

    }

    @Override
    public void eliminar(String codigo) throws PersistenciaException {

    }

}
