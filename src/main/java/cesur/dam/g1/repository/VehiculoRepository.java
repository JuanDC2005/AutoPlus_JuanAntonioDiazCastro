package cesur.dam.g1.repository;

import cesur.dam.g1.models.Reparacion;
import cesur.dam.g1.models.Vehiculo;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class VehiculoRepository {

    private final List<Vehiculo> vehiculos = new ArrayList<>();
    private int siguienteIdVehiculo = 1;
    private int siguienteIdReparacion = 1;

    public VehiculoRepository() {
        cargarDatosEjemplo();
    }

    public List<Vehiculo> findAll() {
        return new ArrayList<>(vehiculos);
    }

    public Vehiculo save(Vehiculo vehiculo) {
        vehiculo.setId(siguienteIdVehiculo++);
        vehiculos.add(vehiculo);
        return vehiculo;
    }

    public void delete(Vehiculo vehiculo) {
        vehiculos.remove(vehiculo);
    }

    public Reparacion saveReparacion(Vehiculo vehiculo, Reparacion reparacion) {
        reparacion.setId(siguienteIdReparacion++);
        vehiculo.addReparacion(reparacion);
        return reparacion;
    }

    private void cargarDatosEjemplo() {
        Vehiculo v1 = save(new Vehiculo("1234ABC", "Turismo", LocalDate.of(2018, 6, 20), "Javier Ortega", "600555666"));
        Vehiculo v2 = save(new Vehiculo("5678BCD", "Turismo", LocalDate.of(2021, 7, 5), "Ana López García", "611222333"));
        Vehiculo v3 = save(new Vehiculo("9012FGH", "Turismo", LocalDate.of(2016, 11, 23), "Carmen Ruiz Delgado", null));
        Vehiculo v4 = save(new Vehiculo("3456JKL", "Moto", LocalDate.of(2022, 4, 18), "Luis Martín Gómez", "622333444"));
        save(new Vehiculo("7890MNP", "Moto", null, "Lucía Fernández Sanz", "633444555"));
        Vehiculo v6 = save(new Vehiculo("2468RST", "Furgoneta", LocalDate.of(2018, 1, 30), "Pedro Sánchez Romero", "644555666"));
        save(new Vehiculo("1357VWX", "Furgoneta", LocalDate.of(2023, 6, 14), "Elena Torres Vidal", "655666777"));

        saveReparacion(v1, new Reparacion(LocalDate.of(2025, 2, 14), "Cambio de frenos", 180.50));
        saveReparacion(v1, new Reparacion(LocalDate.of(2025, 3, 2), "Revisión pre-ITV", 65.00));
        saveReparacion(v2, new Reparacion(LocalDate.of(2026, 9, 15), "Revisión de los 60.000 km", 210.50));
        saveReparacion(v3, new Reparacion(LocalDate.of(2026, 12, 1), "Sustitución de la batería", 120.00));
        saveReparacion(v4, new Reparacion(LocalDate.of(2026, 8, 22), "Cambio de neumático trasero", 95.00));
        saveReparacion(v6, new Reparacion(LocalDate.of(2026, 7, 10), "Embrague completo", 650.00));
        saveReparacion(v6, new Reparacion(LocalDate.of(2026, 11, 28), "Cambio de aceite", 75.00));
    }
}
