package cl.duoc.pasteleria.dao;

import cl.duoc.pasteleria.model.Cliente;
import cl.duoc.pasteleria.model.Producto;
import java.util.List;

public interface ProductoDao {
    List<Producto> obtenerTodos() throws PersistenciaException;

    void insertar(Producto producto) throws PersistenciaException;

    void actualizar(Producto producto) throws PersistenciaException;

    void eliminar (String codigo) throws PersistenciaException;

    Cliente buscarCliente(String rut) throws PersistenciaException;

    List<Producto> buscarProducto(String nombre) throws PersistenciaException;

    boolean existeCodigo(String codigo) throws PersistenciaException;
}
