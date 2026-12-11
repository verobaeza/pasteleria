package cl.duoc.pasteleria.controller;

import cl.duoc.pasteleria.dao.PersistenciaException;
import cl.duoc.pasteleria.dao.ProductoDaoImpl;
import cl.duoc.pasteleria.model.Cliente;
import cl.duoc.pasteleria.model.Cupcake;
import cl.duoc.pasteleria.model.Producto;
import cl.duoc.pasteleria.model.Torta;
import javafx.beans.property.SimpleObjectProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;

import java.sql.SQLException;

public class ListaController {
    @FXML private TableView<Producto> tablaProductos;
    @FXML private TableColumn<Producto, String> colCodigo;
    @FXML private TableColumn<Producto, String> colNombre;
    @FXML private TableColumn<Producto, Integer> colCantidad;
    @FXML private TableColumn<Producto, String> colRutCliente;
    @FXML private TableColumn<Producto, Double> colPrecio;
    @FXML private TableColumn<Producto, String> colTipo;

    @FXML private Label lblEstado;

    private final ProductoDaoImpl productoDao = new ProductoDaoImpl();
    private final ObservableList<Producto> listaProductos = FXCollections.observableArrayList();

    @FXML
    public void initialize() {
        colCodigo.setCellValueFactory(new PropertyValueFactory<>("codigo"));
        colNombre.setCellValueFactory(new PropertyValueFactory<>("nombre"));
        colCantidad.setCellValueFactory(new PropertyValueFactory<>("cantidad"));
        colRutCliente.setCellValueFactory(cellData -> {
            Cliente cliente = cellData.getValue().getCliente();
            return new SimpleStringProperty(cliente.getRut());
        });
        colPrecio.setCellValueFactory(new PropertyValueFactory<>("precioFinal"));
        colTipo.setCellValueFactory(cellData -> {
            Producto prod = cellData.getValue();
            String tipo="";
            if (prod instanceof Torta) {
                tipo = "Torta";
            } else if (prod instanceof Cupcake) {
                tipo = "Cupcake";
            }
            return new SimpleStringProperty(tipo);
        });

        //cargarProductos();
    }



}
