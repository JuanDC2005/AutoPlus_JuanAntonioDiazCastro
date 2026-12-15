package cesur.dam.g1.controllers;

import cesur.dam.g1.AppG1;
import cesur.dam.g1.common.AppContext;
import cesur.dam.g1.common.SceneNavigator;
import cesur.dam.g1.models.Vehiculo;
import cesur.dam.g1.service.TallerService;
import javafx.beans.property.SimpleStringProperty;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ButtonType;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;

import java.net.URL;
import java.util.Optional;
import java.util.ResourceBundle;

public class MainController implements Initializable {

    @FXML
    private TextField txtBuscar;
    @FXML
    private ComboBox<String> cbTipo;
    @FXML
    private TableView<Vehiculo> table;
    @FXML
    private Button btnEliminar;
    @FXML
    private Button btnFicha;
    @FXML
    private Label lblTurismos;
    @FXML
    private Label lblFurgonetas;
    @FXML
    private Label lblMotos;
    @FXML
    private Label lblTotal;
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

        btnEliminar.setDisable(true);
        btnFicha.setDisable(true);
        table.getSelectionModel().selectedItemProperty().addListener((observable, oldSelection, newSelection) -> {
            btnEliminar.setDisable(newSelection == null);
            btnFicha.setDisable(newSelection == null);
        });

        table.setOnMouseClicked(event -> {
            if (event.getClickCount() == 2 && table.getSelectionModel().getSelectedItem() != null) {
                verFicha(null);
            }
        });

        filtrar();
        actualizarResumen();
    }

    @FXML
    public void eliminar(ActionEvent actionEvent) {
        Vehiculo vehiculo = table.getSelectionModel().getSelectedItem();
        if (vehiculo == null) {
            return;
        }

        Alert alert = new Alert(Alert.AlertType.CONFIRMATION);
        alert.setTitle("Eliminar vehículo");
        alert.setHeaderText("¿Eliminar el vehículo " + vehiculo.getMatricula() + "?");
        alert.setContentText("Propietario: " + vehiculo.getPropietario()
                + "\nSe borrarán también sus " + vehiculo.getReparaciones().size() + " reparaciones."
                + "\nEsta acción no se puede deshacer.");
        alert.getDialogPane().getStylesheets().add(AppG1.class.getResource("style.css").toExternalForm());
        alert.initOwner(table.getScene().getWindow());

        Optional<ButtonType> respuesta = alert.showAndWait();
        if (respuesta.isPresent() && respuesta.get() == ButtonType.OK) {
            service.bajaVehiculo(vehiculo);
            filtrar();
            actualizarResumen();
        }
    }

    @FXML
    public void verFicha(ActionEvent actionEvent) {
        Vehiculo vehiculo = table.getSelectionModel().getSelectedItem();
        if (vehiculo == null) {
            return;
        }
        AppContext.getInstance().put("vehiculo", vehiculo);
        SceneNavigator.navigateToInjection("ficha-view.fxml", "Taller AutoPlus - Ficha del vehículo");
    }

    @FXML
    public void nuevoVehiculo(ActionEvent actionEvent) {
        SceneNavigator.navigateToInjection("alta-view.fxml", "Taller AutoPlus - Nuevo vehículo");
    }

    private void actualizarResumen() {
        lblTurismos.setText("Turismos: " + service.contarPorTipo("Turismo"));
        lblFurgonetas.setText("Furgonetas: " + service.contarPorTipo("Furgoneta"));
        lblMotos.setText("Motos: " + service.contarPorTipo("Moto"));
        lblTotal.setText(String.format("%.2f €", service.totalFacturado()));
    }

    private void filtrar() {
        table.getItems().clear();
        table.getItems().addAll(service.buscarVehiculos(txtBuscar.getText(), cbTipo.getValue()));
    }
}
