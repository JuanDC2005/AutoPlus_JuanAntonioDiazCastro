package cesur.dam.g1.controllers;

import cesur.dam.g1.models.Vehiculo;
import cesur.dam.g1.service.TallerService;
import javafx.beans.property.SimpleStringProperty;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.ComboBox;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;

import java.net.URL;
import java.util.ResourceBundle;

public class MainController implements Initializable {

    @FXML
    private TextField txtBuscar;
    @FXML
    private ComboBox<String> cbTipo;
    @FXML
    private TableView<Vehiculo> table;
    @FXML
    private TableColumn<Vehiculo, String> cMatricula;
    @FXML
    private TableColumn<Vehiculo, String> cTipo;
    @FXML
    private TableColumn<Vehiculo, String> cPropietario;

    private final TallerService service;

    public MainController(TallerService service) {
        this.service = service;
    }

    @Override
    public void initialize(URL location, ResourceBundle resources) {
        cMatricula.setCellValueFactory(row -> new SimpleStringProperty(row.getValue().getMatricula()));
        cTipo.setCellValueFactory(row -> new SimpleStringProperty(row.getValue().getTipo()));
        cPropietario.setCellValueFactory(row -> new SimpleStringProperty(row.getValue().getPropietario()));

        cbTipo.getItems().add(TallerService.TODOS);
        cbTipo.getItems().addAll(TallerService.TIPOS);
        cbTipo.getSelectionModel().selectFirst();

        txtBuscar.textProperty().addListener((observable, oldValue, newValue) -> filtrar());
        cbTipo.valueProperty().addListener((observable, oldValue, newValue) -> filtrar());

        filtrar();
    }

    private void filtrar() {
        table.getItems().clear();
        table.getItems().addAll(service.buscarVehiculos(txtBuscar.getText(), cbTipo.getValue()));
    }
}
