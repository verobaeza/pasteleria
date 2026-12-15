package cl.duoc.pasteleria.app;

import cl.duoc.pasteleria.controller.FormController;
import cl.duoc.pasteleria.model.Producto;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;
import java.net.URL;

public final class AppNavigator {
    private static Stage mainStage;
    private AppNavigator() {
    }

    public static void setStage(Stage stage) {
        mainStage = stage;
    }

    public static void showView(String fxml, String title) {

        URL resource = AppNavigator.class.getResource("/cl/duoc/pasteleria/view/" + fxml);
        if (resource == null) {
            throw new IllegalArgumentException("No se encontró la vista: /view/" + fxml);
        }
        try {
            Parent root = new FXMLLoader(resource).load();
            Scene scene = new Scene(root);
            URL css = AppNavigator.class.getResource("/cl/duoc/pasteleria/view/styles.css");
            if (css != null) {
                scene.getStylesheets().add(css.toExternalForm());
            }
            mainStage.setTitle(title);
            mainStage.setScene(scene);
            mainStage.show();
        } catch (IOException e) {
            throw new RuntimeException("No se pudo cargar la vista " + fxml, e);
        }
    }

    public static void abrirFormularioParaEditar(Producto producto) {
        URL resource = AppNavigator.class.getResource("/cl/duoc/pasteleria/view/form-view.fxml");

        if (resource == null) {
            throw new IllegalArgumentException("No se encontró la vista form-view.fxml");
        }

        try {
            FXMLLoader loader = new FXMLLoader(resource);
            Parent root = loader.load();
            FormController controller = loader.getController();
            controller.setProducto(producto);

            Scene scene = new Scene(root);

            URL css = AppNavigator.class.getResource("/cl/duoc/pasteleria/view/styles.css");

            if (css != null) {
                scene.getStylesheets().add(css.toExternalForm());
            }

            mainStage.setTitle("Editar producto");
            mainStage.setScene(scene);
            mainStage.show();

        } catch (IOException e) {
            throw new RuntimeException("No se pudo cargar el formulario.", e);
        }
    }

}
