package cesur.dam.g1;

import cesur.dam.g1.common.SceneNavigator;
import javafx.application.Application;
import javafx.scene.image.Image;
import javafx.stage.Stage;

public class AppG1 extends Application {

    @Override
    public void start(Stage stage) {
        stage.getIcons().add(new Image(AppG1.class.getResourceAsStream("img/icono.png")));
        SceneNavigator.setStage(stage);
        SceneNavigator.navigateToInjection("main-view.fxml", "Taller AutoPlus - Vehículos");
        stage.show();
    }
}
