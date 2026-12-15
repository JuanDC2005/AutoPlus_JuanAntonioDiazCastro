package cesur.dam.g1.controllers;

import cesur.dam.g1.AppG1;
import cesur.dam.g1.common.AppContext;
import cesur.dam.g1.common.SceneNavigator;
import cesur.dam.g1.models.Reparacion;
import cesur.dam.g1.models.Vehiculo;
import cesur.dam.g1.service.TallerService;
import javafx.beans.property.SimpleStringProperty;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Alert;
import javafx.scene.control.DatePicker;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.TextFormatter;

import java.net.URL;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ResourceBundle;

public class FichaController implements Initializable {

    private static final DateTimeFormatter FORMATO_FECHA = DateTimeFormatter.ofPattern("dd/MM/yyyy");

    @FXML
    private TableView<Reparacion> tablaReparaciones;
    @FXML
    private TableColumn<Reparacion, String> cFecha;
    @FXML
    private TableColumn<Reparacion, String> cMotivo;
    @FXML
    private TableColumn<Reparacion, String> cImporte;
    @FXML
    private Label lblMatricula;
    @FXML
    private Label lblTipo;
    @FXML
    private Label lblFecha;
    @FXML
    private Label lblPropietario;
    @FXML
    private Label lblTelefono;
    @FXML
    private DatePicker dpNuevaFecha;
    @FXML
    private TextField txtMotivo;
    @FXML
    private TextField txtImporte;

    private final TallerService service;

    public FichaController(TallerService service) {
        this.service = service;
    }

    @Override
    public void initialize(URL location, ResourceBundle resources) {
        cFecha.setCellValueFactory(row -> new SimpleStringProperty(row.getValue().getFecha().format(FORMATO_FECHA)));
        cMotivo.setCellValueFactory(row -> new SimpleStringProperty(row.getValue().getMotivo()));
        cImporte.setCellValueFactory(row -> new SimpleStringProperty(String.format("%.2f €", row.getValue().getImporte())));

        if (AppContext.getInstance().getDatos().containsKey("vehiculo")) {
            Vehiculo vehiculo = (Vehiculo) AppContext.getInstance().get("vehiculo");

            lblMatricula.setText("Matrícula: " + vehiculo.getMatricula());
            lblTipo.setText("Tipo: " + vehiculo.getTipo());
            lblFecha.setText("Matriculación: " + (vehiculo.getFechaMatriculacion() == null
                    ? "sin fecha" : vehiculo.getFechaMatriculacion().format(FORMATO_FECHA)));
            lblPropietario.setText("Propietario: " + vehiculo.getPropietario());
            lblTelefono.setText("Teléfono: " + (vehiculo.getTelefono() == null ? "sin teléfono" : vehiculo.getTelefono()));

            tablaReparaciones.getItems().addAll(vehiculo.getReparaciones());
        }

        dpNuevaFecha.setEditable(false);
        dpNuevaFecha.setPromptText("Fecha");
        txtMotivo.setPromptText("Motivo de la reparación");
        txtImporte.setPromptText("Importe €");
        txtImporte.setTextFormatter(new TextFormatter<String>(cambio ->
                cambio.getControlNewText().matches("\\d*([.,]\\d{0,2})?") ? cambio : null));
    }

    @FXML
    public void registrar(ActionEvent actionEvent) {
        if (!AppContext.getInstance().getDatos().containsKey("vehiculo")) {
            return;
        }
        Vehiculo vehiculo = (Vehiculo) AppContext.getInstance().get("vehiculo");

        LocalDate fecha = dpNuevaFecha.getValue();
        String motivo = txtMotivo.getText().trim();
        String textoImporte = txtImporte.getText().trim().replace(",", ".");

        if (fecha == null || fecha.isAfter(LocalDate.now())) {
            mostrarAviso("Elige una fecha válida (no futura).");
            return;
        }
        if (motivo.isEmpty()) {
            mostrarAviso("El motivo es obligatorio.");
            return;
        }
        double importe;
        try {
            importe = Double.parseDouble(textoImporte);
        } catch (NumberFormatException e) {
            mostrarAviso("El importe debe ser un número, por ejemplo 65,50.");
            return;
        }
        if (importe <= 0) {
            mostrarAviso("El importe debe ser mayor que 0.");
            return;
        }

        Reparacion reparacion = service.registrarReparacion(vehiculo, new Reparacion(fecha, motivo, importe));
        tablaReparaciones.getItems().add(reparacion);

        dpNuevaFecha.setValue(null);
        txtMotivo.clear();
        txtImporte.clear();
    }

    private void mostrarAviso(String mensaje) {
        Alert alert = new Alert(Alert.AlertType.WARNING);
        alert.setTitle("Registrar reparación");
        alert.setHeaderText(null);
        alert.setContentText(mensaje);
        alert.getDialogPane().getStylesheets().add(AppG1.class.getResource("style.css").toExternalForm());
        alert.initOwner(tablaReparaciones.getScene().getWindow());
        alert.showAndWait();
    }

    @FXML
    public void volver(ActionEvent actionEvent) {
        SceneNavigator.navigateToInjection("main-view.fxml", "Taller AutoPlus - Vehículos");
    }
}
