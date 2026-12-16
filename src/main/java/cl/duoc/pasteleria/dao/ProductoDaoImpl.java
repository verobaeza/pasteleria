package cl.duoc.pasteleria.dao;

import cl.duoc.pasteleria.database.DatabaseConnection;
import cl.duoc.pasteleria.model.Cliente;
import cl.duoc.pasteleria.model.Cupcake;
import cl.duoc.pasteleria.model.Producto;
import cl.duoc.pasteleria.model.Torta;
import javafx.collections.ObservableList;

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
                " ON p.rut_cliente = c.rut";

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
        if (producto instanceof Torta) {
            Torta torta = (Torta) producto;
            String sql = "INSERT INTO producto (codigo, nombre, cantidad, precioBase, id_tipo, rut_cliente," +
                    "relleno, masa) VALUES (?, ?, ?, ?,?,?,?,?)";
            try (Connection con =DatabaseConnection.getConnection();
                 PreparedStatement ps = con.prepareStatement(sql);) {
                ps.setString(1, torta.getCodigo());
                ps.setString(2,torta.getNombre());
                ps.setInt(3, torta.getCantidad());
                ps.setDouble(4, torta.getPrecioBase());
                ps.setInt(5, 1);
                ps.setString(6, torta.getCliente().getRut());
                ps.setString(7, torta.getRelleno());
                ps.setString(8, torta.getMasa());
                ps.executeUpdate();

            } catch (SQLException e) {
                throw new PersistenciaException("Error al insertar el producto en la base de datos.", e);
            }
        } else if (producto instanceof Cupcake) {
            Cupcake cupcake = (Cupcake) producto;
            String sql = "INSERT INTO producto (codigo, nombre, cantidad, precioBase, id_tipo, rut_cliente," +
                    "cobertura, conCajaRegalo) VALUES (?, ?, ?, ?,?,?,?,?)";
            try(Connection con =DatabaseConnection.getConnection();
                PreparedStatement ps = con.prepareStatement(sql);) {
                ps.setString(1, cupcake.getCodigo());
                ps.setString(2,cupcake.getNombre());
                ps.setInt(3, cupcake.getCantidad());
                ps.setDouble(4, cupcake.getPrecioBase());
                ps.setInt(5, 2);
                ps.setString(6, cupcake.getCliente().getRut());
                ps.setString(7, cupcake.getCobertura());
                ps.setBoolean(8, cupcake.isConCajaRegalo());
                ps.executeUpdate();
            } catch (SQLException e) {
                throw new PersistenciaException("Error al insertar el producto en la base de datos.", e);
            }
        }

    }

    @Override
    public void actualizar(Producto producto) throws PersistenciaException {
        if (producto instanceof Torta) {
            Torta torta = (Torta) producto;
            String sql = "UPDATE producto SET nombre=?, cantidad=?, precioBase=?, rut_cliente=?, relleno=?, masa =?, cobertura=null, conCajaRegalo=null , id_tipo =1 WHERE codigo=?";
            try (Connection con =DatabaseConnection.getConnection();
                 PreparedStatement ps = con.prepareStatement(sql);) {
                ps.setString(1,torta.getNombre());
                ps.setInt(2, torta.getCantidad());
                ps.setDouble(3, torta.getPrecioBase());
                ps.setString(4, torta.getCliente().getRut());
                ps.setString(5, torta.getRelleno());
                ps.setString(6, torta.getMasa());
                ps.setString(7, torta.getCodigo());
                ps.executeUpdate();

            } catch (SQLException e) {
                throw new PersistenciaException("Error al actualizar el producto en la base de datos.", e);
            }
        } else if (producto instanceof Cupcake) {
            Cupcake cupcake = (Cupcake) producto;
            String sql = "UPDATE producto SET nombre=?, cantidad=?, precioBase=?, rut_cliente=?, relleno=null, masa =null, cobertura=?, conCajaRegalo=? , id_tipo =2 WHERE codigo=?";
            try(Connection con =DatabaseConnection.getConnection();
                PreparedStatement ps = con.prepareStatement(sql);) {
                ps.setString(1,cupcake.getNombre());
                ps.setInt(2, cupcake.getCantidad());
                ps.setDouble(3, cupcake.getPrecioBase());
                ps.setString(4, cupcake.getCliente().getRut());
                ps.setString(5, cupcake.getCobertura());
                ps.setBoolean(6, cupcake.isConCajaRegalo());
                ps.setString(7, cupcake.getCodigo());
                ps.executeUpdate();
            } catch (SQLException e) {
                throw new PersistenciaException("Error al insertar el producto en la base de datos.", e);
            }
        }



    }

    @Override
    public void eliminar(String codigo) throws PersistenciaException {
        String sql = "DELETE FROM producto WHERE codigo=?";
        try (Connection con = DatabaseConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, codigo);
            ps.executeUpdate();
        } catch (SQLException e) {
            throw new PersistenciaException("Error al eliminar el producto de la base de datos", e);
        }


    }

    public Cliente buscarCliente(String rutCliente) throws PersistenciaException{
        String sql = "SELECT * FROM cliente WHERE rut = ?";
        try (Connection con = DatabaseConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, rutCliente);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return new Cliente(
                            rs.getString("rut"),
                            rs.getString("nombreCompleto"),
                            rs.getString("telefono"));
                }
                return null;
            }

        } catch (SQLException e) {
            throw new PersistenciaException("Error al buscar cliente.", e);
        }
    }

    @Override
    public List<Producto> buscarProducto(String nombre) throws PersistenciaException {
        List<Producto> listaProducto = new ArrayList<>();

        String sql = "SELECT p.*, c.nombreCompleto, c.telefono FROM producto p JOIN cliente c" +
                " ON p.rut_cliente = c.rut WHERE p.nombre LIKE ?";

        try (Connection con = DatabaseConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, "%" + nombre + "%");

            try (ResultSet rs = ps.executeQuery()) {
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
                    } else if (tipo == 2) {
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
            }

        } catch (SQLException e) {
            throw new PersistenciaException("Error al buscar productos por nombre.", e);
        }

        return listaProducto;
    }

    public boolean existeCodigo(String codigo) throws PersistenciaException {
        String sql = "SELECT * FROM producto WHERE codigo = ?";

        try (Connection con = DatabaseConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, codigo);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return true;
                } else {
                    return false;
                }
            }

        } catch (SQLException e) {
            throw new PersistenciaException("Error al verificar el código del producto.", e);
        }
    }

}
