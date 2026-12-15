package cesur.dam.g1.controllers;

import cesur.dam.g1.common.SceneNavigator;
import cesur.dam.g1.models.Vehiculo;
import cesur.dam.g1.service.TallerService;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.ComboBox;
import javafx.scene.control.DatePicker;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.control.TextFormatter;

import java.net.URL;
import java.time.LocalDate;
import java.util.ResourceBundle;

public class AltaController implements Initializable {

    @FXML
    private TextField txtMatricula;
    @FXML
    private ComboBox<String> cbTipo;
    @FXML
    private DatePicker dpFecha;
    @FXML
    private TextField txtPropietario;
    @FXML
    private TextField txtTelefono;
    @FXML
    private Label lblError;

    private final TallerService service;

    public AltaController(TallerService service) {
        this.service = service;
    }

    @Override
    public void initialize(URL location, ResourceBundle resources) {
        cbTipo.getItems().addAll(TallerService.TIPOS);
        dpFecha.setEditable(false);

        txtTelefono.setTextFormatter(new TextFormatter<String>(cambio ->
                cambio.getControlNewText().matches("\\d*") ? cambio : null));
    }

    @FXML
    public void guardar(ActionEvent actionEvent) {
        String matricula = txtMatricula.getText().trim().toUpperCase();
        String tipo = cbTipo.getValue();
        LocalDate fecha = dpFecha.getValue();
        String propietario = txtPropietario.getText().trim();
        String telefono = txtTelefono.getText().trim();

        if (matricula.isEmpty()) {
            mostrarError("La matrícula es obligatoria.");
            return;
        }
        if (!matricula.matches("\\d{4}[A-Z]{3}")) {
            mostrarError("La matrícula debe tener 4 números y 3 letras, por ejemplo 1234ABC.");
            return;
        }
        if (service.existeMatricula(matricula)) {
            mostrarError("Ya existe un vehículo con la matrícula " + matricula + ".");
            return;
        }
        if (tipo == null) {
            mostrarError("Elige el tipo de vehículo.");
            return;
        }
        if (fecha != null && fecha.isAfter(LocalDate.now())) {
            mostrarError("La fecha de matriculación no puede ser futura.");
            return;
        }
        if (propietario.isEmpty()) {
            mostrarError("El propietario es obligatorio.");
            return;
        }

        service.altaVehiculo(new Vehiculo(matricula, tipo, fecha, propietario, telefono.isEmpty() ? null : telefono));
        SceneNavigator.navigateToInjection("main-view.fxml", "Taller AutoPlus - Vehículos");
    }

    @FXML
    public void cancelar(ActionEvent actionEvent) {
        SceneNavigator.navigateToInjection("main-view.fxml", "Taller AutoPlus - Vehículos");
    }

    private void mostrarError(String mensaje) {
        lblError.setText(mensaje);
        lblError.setVisible(true);
    }
}
