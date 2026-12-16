package cl.duoc.pasteleria.controller;

import cl.duoc.pasteleria.app.AppNavigator;
import cl.duoc.pasteleria.dao.PersistenciaException;
import cl.duoc.pasteleria.model.Cliente;
import cl.duoc.pasteleria.model.Cupcake;
import cl.duoc.pasteleria.model.Producto;
import cl.duoc.pasteleria.model.Torta;
import cl.duoc.pasteleria.repository.ProductoRepository;
import javafx.fxml.FXML;
import javafx.scene.control.*;

import java.sql.SQLException;

public class FormController {
    @FXML private ComboBox<String> cmbTipo;
    @FXML private TextField txtCodigo;
    @FXML private TextField txtNombre;
    @FXML private TextField txtCantidad;
    @FXML private TextField txtPrecioBase;
    @FXML private TextField txtRutCliente;
    @FXML private ComboBox<String> cmbRelleno;
    @FXML private TextField txtMasa;
    @FXML private TextField txtCobertura;
    @FXML private CheckBox chkConCajaRegalo;

    @FXML private Label lblEstado;

    private final ProductoRepository repository = new ProductoRepository();

    private Producto productoEditar;

    @FXML
    public void setProducto(Producto producto) {
        this.productoEditar = producto;

        txtCodigo.setText(producto.getCodigo());
        txtCodigo.setDisable(true); // no editable

        cmbTipo.setValue(producto instanceof Torta ? "Torta" : "Cupcake");
        cmbTipo.setDisable(true); // no editable

        txtNombre.setText(producto.getNombre());
        txtCantidad.setText(String.valueOf(producto.getCantidad()));
        txtPrecioBase.setText(String.valueOf((int) producto.getPrecioBase()));
        txtRutCliente.setText(producto.getCliente().getRut());

        if (producto instanceof Torta torta) {
            cmbRelleno.setValue(torta.getRelleno());
            txtMasa.setText(torta.getMasa());
            cmbRelleno.setDisable(false);
            txtMasa.setDisable(false);
        } else if (producto instanceof Cupcake cupcake) {
            txtCobertura.setText(cupcake.getCobertura());
            chkConCajaRegalo.setSelected(cupcake.isConCajaRegalo());
            txtCobertura.setDisable(false);
            chkConCajaRegalo.setDisable(false);
        }

    }


    @FXML
    public void initialize() {
        cmbTipo.getItems().addAll("Torta", "Cupcake");
        cmbRelleno.getItems().addAll("Manjar", "Frambuesa", "Chocolate");
        cmbRelleno.setDisable(true);
        txtMasa.setDisable(true);
        txtCobertura.setDisable(true);
        chkConCajaRegalo.setDisable(true);

        cmbTipo.setOnAction((e) -> {
            String tipo = (String) cmbTipo.getValue();
            cmbRelleno.setDisable(!"Torta".equals(tipo));
            txtMasa.setDisable(!"Torta".equals(tipo));

            txtCobertura.setDisable(!"Cupcake".equals(tipo));
            chkConCajaRegalo.setDisable(!"Cupcake".equals(tipo));
        });
    }

    @FXML
    private void guardarProducto() {
        String tipo = cmbTipo.getValue();
        String codigo = txtCodigo.getText() == null ? "" : txtCodigo.getText().trim();
        String nombre = txtNombre.getText() == null ? "" : txtNombre.getText().trim();
        String cantidadTexto = txtCantidad.getText() == null ? "" : txtCantidad.getText().trim();
        String precioBaseTexto = txtPrecioBase.getText() == null ? "" : txtPrecioBase.getText().trim();
        String rutCliente = txtRutCliente.getText() == null ? "" : txtRutCliente.getText().trim();

        if (tipo == null) {
            mostrarError("El tipo es obligatorio");
            cmbTipo.requestFocus();
            return;
        }

        if (codigo.isEmpty()) {
            mostrarError("El código es obligatorio.");
            txtCodigo.requestFocus();
            return;
        }

        try {
            if (productoEditar == null && repository.existeCodigo(codigo)) {
                mostrarError("Ya existe un producto registrado con el código " + codigo);
                txtCodigo.requestFocus();
                return;
            }

        } catch (PersistenciaException e) {
            mostrarError("No fue posible verificar el código del producto.");
            return;
        }

        if (nombre.isEmpty()) {
            mostrarError("El nombre es obligatorio.");
            txtNombre.requestFocus();
            return;
        }

        int cantidad;
        try {
            cantidad = Integer.parseInt(cantidadTexto);
        } catch (NumberFormatException ex) {
            mostrarError("El cantidad debe ser numérica.");
            txtCantidad.requestFocus();
            return;
        }
        if (cantidad <= 0) {
            mostrarError("La cantidad debe ser mayor a cero.");
            txtCantidad.requestFocus();
            return;
        }

        double precioBase;
        try {
            precioBase = Double.parseDouble(precioBaseTexto);
        } catch (NumberFormatException ex) {
            mostrarError("El precio base debe ser numérico.");
            txtPrecioBase.requestFocus();
            return;
        }
        if (precioBase <= 0) {
            mostrarError("El precio base debe ser mayor a cero.");
            txtPrecioBase.requestFocus();
            return;
        }

        if (rutCliente.isEmpty()) {
            mostrarError("El RUT del cliente es obligatorio.");
            txtRutCliente.requestFocus();
            return;
        }


        try {
            Cliente cliente = repository.buscarCliente(rutCliente);
            if (cliente == null) {
                mostrarError("No existe un cliente registrado con el RUT " + rutCliente);
                return;
            }

            if (tipo.equals("Torta")) {
                String relleno = cmbRelleno.getValue();
                String masa  = txtMasa.getText() == null ? "" : txtMasa.getText().trim();
                if (relleno == null) {
                    mostrarError("El relleno es obligatorio.");
                    cmbRelleno.requestFocus();
                    return;
                }

                if (masa.isEmpty()) {
                    mostrarError("La masa es obligatoria");
                    txtMasa.requestFocus();
                    return;
                }

                Torta torta = new Torta(codigo, nombre, cantidad, precioBase, cliente, relleno, masa);

                if (productoEditar == null) {
                    repository.insertar(torta);
                } else {
                    repository.actualizar(torta);
                }

            } else if (tipo.equals("Cupcake")) {
                String cobertura = txtCobertura.getText() == null ? "" : txtCobertura.getText().trim();
                boolean conCajaRegalo = chkConCajaRegalo.isSelected();

                if (cobertura.isEmpty()) {
                    mostrarError("La cobertura es obligatoria.");
                    txtCobertura.requestFocus();
                    return;
                }

                Cupcake cupcake = new Cupcake(codigo, nombre, cantidad, precioBase, cliente, cobertura, conCajaRegalo);

                if (productoEditar == null) {
                    repository.insertar(cupcake);

                } else {
                    repository.actualizar(cupcake);
                }
            }
            volverLista();

        } catch (PersistenciaException e) {
            mostrarError("No fue posible guardar el producto.");
        }

    }

    @FXML
    private void volverLista() {
        AppNavigator.showView("lista-view.fxml", "Gestor de Productos");
    }

    private void mostrarError(String mensaje) {
        lblEstado.getStyleClass().remove("label-success");
        if (!lblEstado.getStyleClass().contains("label-error")) {
            lblEstado.getStyleClass().add("label-error");
        }
        lblEstado.setText(mensaje);
    }
}
