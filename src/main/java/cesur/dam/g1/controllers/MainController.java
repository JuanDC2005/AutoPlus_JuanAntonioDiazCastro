package cesur.dam.g1.controllers;

import cesur.dam.g1.service.TallerService;
import javafx.fxml.Initializable;

import java.net.URL;
import java.util.ResourceBundle;

public class MainController implements Initializable {

    private final TallerService service;

    public MainController(TallerService service) {
        this.service = service;
    }

    @Override
    public void initialize(URL location, ResourceBundle resources) {
    }
}
