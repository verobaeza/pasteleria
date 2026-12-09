package cl.duoc.pasteleria;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;
import java.net.URL;

public class App extends Application {
    @Override
    public void start(Stage stage) throws Exception {
        URL vista = App.class.getResource("/cl/duoc/pasteleria/view/hello-view.fxml");
        if (vista == null) {
            System.out.println("No se encontró la vista principal");
            System.exit(0);;
        }
        Parent root = FXMLLoader.load(vista);
        stage.setTitle("Pastelería");
        stage.setScene(new Scene(root));
        stage.show();
    }
}
