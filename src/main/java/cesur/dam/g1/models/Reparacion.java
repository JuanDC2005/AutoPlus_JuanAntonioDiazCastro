package cesur.dam.g1.models;

import lombok.Data;

import java.time.LocalDate;

@Data
public class Reparacion {

    private Integer id;
    private LocalDate fecha;
    private String motivo;
    private double importe;

    public Reparacion(LocalDate fecha, String motivo, double importe) {
        this.fecha = fecha;
        this.motivo = motivo;
        this.importe = importe;
    }
}
