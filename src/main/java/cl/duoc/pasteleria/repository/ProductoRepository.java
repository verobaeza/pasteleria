package cl.duoc.pasteleria.repository;

import cl.duoc.pasteleria.dao.PersistenciaException;
import cl.duoc.pasteleria.dao.ProductoDao;
import cl.duoc.pasteleria.dao.ProductoDaoImpl;
import cl.duoc.pasteleria.model.Cliente;
import cl.duoc.pasteleria.model.Producto;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;

public class ProductoRepository {
    private final ProductoDao productoDao = new ProductoDaoImpl();
    private final ObservableList<Producto> productos = FXCollections.observableArrayList();

    public ObservableList<Producto> getProductos() {
        return productos;
    }

    public void cargarProductos() throws PersistenciaException {
        productos.setAll(productoDao.obtenerTodos());
    }

    public void insertar (Producto producto) throws PersistenciaException {
        productoDao.insertar(producto);
    }

    public void eliminar (String codigo) throws PersistenciaException {
        productoDao.eliminar(codigo);
    }

    public void actualizar (Producto producto) throws PersistenciaException {
        productoDao.actualizar(producto);
    }

    public Cliente buscarCliente (String rutCliente) throws PersistenciaException {
        return productoDao.buscarCliente(rutCliente);
    }

    public void buscarProducto(String buscar) throws PersistenciaException {
        productos.setAll(productoDao.buscarProducto(buscar));
    }

    public boolean existeCodigo(String codigo) throws PersistenciaException {
        return productoDao.existeCodigo(codigo);
    }
}
