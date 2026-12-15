package cesur.dam.g1.models;

import lombok.Data;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Data
public class Vehiculo {

    private Integer id;
    private String matricula;
    private String tipo;
    private LocalDate fechaMatriculacion;
    private String propietario;
    private String telefono;
    private List<Reparacion> reparaciones = new ArrayList<>();

    public Vehiculo(String matricula, String tipo, LocalDate fechaMatriculacion, String propietario, String telefono) {
        this.matricula = matricula;
        this.tipo = tipo;
        this.fechaMatriculacion = fechaMatriculacion;
        this.propietario = propietario;
        this.telefono = telefono;
    }

    public void addReparacion(Reparacion reparacion) {
        this.reparaciones.add(reparacion);
    }
}
