package cesur.dam.g1;

import cesur.dam.g1.common.SceneNavigator;
import javafx.application.Application;
import javafx.stage.Stage;

public class AppG1 extends Application {

    @Override
    public void start(Stage stage) {
        SceneNavigator.setStage(stage);
        SceneNavigator.navigateToInjection("main-view.fxml", "Taller AutoPlus - Vehículos");
        stage.show();
    }
}
