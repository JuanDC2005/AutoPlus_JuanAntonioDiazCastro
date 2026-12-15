package cesur.dam.g1.common;

import cesur.dam.g1.AppG1;
import cesur.dam.g1.controllers.AltaController;
import cesur.dam.g1.controllers.FichaController;
import cesur.dam.g1.controllers.MainController;
import cesur.dam.g1.service.TallerService;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;

public class SceneNavigator {

    private static Stage stage;

    private static final TallerService service = new TallerService();

    public static void setStage(Stage stage) {
        SceneNavigator.stage = stage;
    }

    public static void navigateToInjection(String fxml, String title) {
        FXMLLoader fxmlLoader = new FXMLLoader(AppG1.class.getResource("views/" + fxml));

        fxmlLoader.setControllerFactory(type -> {
            switch (fxml) {
                case "main-view.fxml": return new MainController(service);
                case "alta-view.fxml": return new AltaController(service);
                case "ficha-view.fxml": return new FichaController(service);
            }
            throw new IllegalArgumentException("Vista no soportada: " + fxml);
        });

        try {
            Scene scene = new Scene(fxmlLoader.load());
            stage.setTitle(title);
            stage.setScene(scene);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}
