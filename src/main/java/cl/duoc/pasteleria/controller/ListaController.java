package cl.duoc.pasteleria.controller;

import cl.duoc.pasteleria.app.AppNavigator;
import cl.duoc.pasteleria.dao.PersistenciaException;
import cl.duoc.pasteleria.model.Cliente;
import cl.duoc.pasteleria.model.Cupcake;
import cl.duoc.pasteleria.model.Producto;
import cl.duoc.pasteleria.model.Torta;
import cl.duoc.pasteleria.repository.ProductoRepository;
import javafx.beans.property.SimpleStringProperty;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;

import java.util.Locale;

public class ListaController {
    @FXML private TextField txtBuscar;

    @FXML private TableView<Producto> tablaProductos;
    @FXML private TableColumn<Producto, String> colCodigo;
    @FXML private TableColumn<Producto, String> colNombre;
    @FXML private TableColumn<Producto, Integer> colCantidad;
    @FXML private TableColumn<Producto, String> colRutCliente;
    @FXML private TableColumn<Producto, String> colPrecio;
    @FXML private TableColumn<Producto, String> colTipo;

    @FXML private Label lblEstado;

    private final ProductoRepository repository = new ProductoRepository();

    private static final Locale LOCALE_CL = Locale.forLanguageTag("es-CL"); // para formatear precio final

    @FXML
    public void initialize() {
        colCodigo.setCellValueFactory(new PropertyValueFactory<>("codigo"));
        colNombre.setCellValueFactory(new PropertyValueFactory<>("nombre"));
        colCantidad.setCellValueFactory(new PropertyValueFactory<>("cantidad"));
        colRutCliente.setCellValueFactory(cellData -> {
            Cliente cliente = cellData.getValue().getCliente();
            return new SimpleStringProperty(cliente.getRut());
        });
        colPrecio.setCellValueFactory(cellData ->
                new SimpleStringProperty(formatearCosto(cellData.getValue().getPrecioFinal()))
        );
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
        tablaProductos.setItems(repository.getProductos());
        cargarProductos();
    }

    private void cargarProductos() {
        try {
            repository.cargarProductos();
            lblEstado.setText("Productos cargados: " + repository.getProductos().size());
        } catch (PersistenciaException e) {
            mostrarError("No fue posible cargar los productos. Revisa MySQL y la conexión.");
        }
    }

    @FXML
    private void eliminarProducto() {
        Producto seleccionado = tablaProductos.getSelectionModel().getSelectedItem();
        if (seleccionado == null) {
            Alert alerta = new Alert(Alert.AlertType.INFORMATION);
            alerta.setTitle("Selecciona un Producto");
            alerta.setHeaderText(null);
            alerta.setContentText("Selecciona una fila de la tabla antes de eliminar.");
            alerta.showAndWait();
            return;
        }
        Alert confirmacion = new Alert(Alert.AlertType.CONFIRMATION);
        confirmacion.setTitle("Confirmar eliminación");
        confirmacion.setHeaderText("¿Eliminar a " + seleccionado.getCodigo() + "?");
        confirmacion.setContentText("Esta acción quitará el registro de la lista actual.");
        confirmacion.showAndWait().filter(respuesta -> respuesta == javafx.scene.control.ButtonType.OK)
                .ifPresent(respuesta -> {
                    try {
                        repository.eliminar(seleccionado.getCodigo());
                    } catch (PersistenciaException e) {
                        mostrarError("No fue posible eliminar el producto.");
                    }
                });
        cargarProductos();

    }

    @FXML
    private void actualizarProducto(){
        Producto seleccionado = tablaProductos.getSelectionModel().getSelectedItem();
        if (seleccionado == null) {
            Alert alerta = new Alert(Alert.AlertType.INFORMATION);
            alerta.setTitle("Selecciona un Producto");
            alerta.setHeaderText(null);
            alerta.setContentText("Selecciona una fila de la tabla para actualizar.");
            alerta.showAndWait();
            return;
        }
        AppNavigator.abrirFormularioParaEditar(seleccionado);
    }

    @FXML
    private void buscarProducto(){
        String buscar = txtBuscar.getText() == null ? "" : txtBuscar.getText().trim();
        if (buscar.isEmpty()) {
            mostrarError("Ingrese un nombre para realizar la búsqueda.");
            txtBuscar.requestFocus();
            return;
        }
        try {
            repository.buscarProducto(buscar);
        } catch (PersistenciaException e) {
            mostrarError("No fue posible cargar los productos.");
        }
    }

    @FXML
    private void limpiarBusqueda() {
        txtBuscar.clear();
        cargarProductos();
    }

    @FXML
    private void mostrarError(String mensaje) {
        lblEstado.getStyleClass().remove("label-success");
        if (!lblEstado.getStyleClass().contains("label-error")) {
            lblEstado.getStyleClass().add("label-error");
        }
        lblEstado.setText(mensaje);

    }

    @FXML
    private void abrirFormulario() {
        AppNavigator.showView("form-view.fxml", "");
    }

    private String formatearCosto(double precioFinal) {
        return String.format(LOCALE_CL, "$%,.0f", precioFinal);
    }

}
