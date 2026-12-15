package cesur.dam.g1.service;

import cesur.dam.g1.models.Reparacion;
import cesur.dam.g1.models.Vehiculo;
import cesur.dam.g1.repository.VehiculoRepository;

import java.util.ArrayList;
import java.util.List;

public class TallerService {

    public static final List<String> TIPOS = List.of("Turismo", "Furgoneta", "Moto");
    public static final String TODOS = "Todos";

    private final VehiculoRepository vehiculoRepo;

    public TallerService() {
        this.vehiculoRepo = new VehiculoRepository();
    }

    public List<Vehiculo> buscarVehiculos(String texto, String tipo) {
        String busqueda = texto == null ? "" : texto.trim().toUpperCase();
        List<Vehiculo> resultado = new ArrayList<>();
        for (Vehiculo v : vehiculoRepo.findAll()) {
            boolean coincideMatricula = v.getMatricula().toUpperCase().contains(busqueda);
            boolean coincideTipo = tipo == null || tipo.equals(TODOS) || v.getTipo().equals(tipo);
            if (coincideMatricula && coincideTipo) {
                resultado.add(v);
            }
        }
        return resultado;
    }

    public boolean existeMatricula(String matricula) {
        for (Vehiculo v : vehiculoRepo.findAll()) {
            if (v.getMatricula().equalsIgnoreCase(matricula)) {
                return true;
            }
        }
        return false;
    }

    public Vehiculo altaVehiculo(Vehiculo vehiculo) {
        return vehiculoRepo.save(vehiculo);
    }

    public void bajaVehiculo(Vehiculo vehiculo) {
        vehiculoRepo.delete(vehiculo);
    }

    public Reparacion registrarReparacion(Vehiculo vehiculo, Reparacion reparacion) {
        return vehiculoRepo.saveReparacion(vehiculo, reparacion);
    }

    public int contarPorTipo(String tipo) {
        int contador = 0;
        for (Vehiculo v : vehiculoRepo.findAll()) {
            if (v.getTipo().equals(tipo)) {
                contador++;
            }
        }
        return contador;
    }

    public double totalFacturado() {
        double total = 0;
        for (Vehiculo v : vehiculoRepo.findAll()) {
            for (Reparacion r : v.getReparaciones()) {
                total += r.getImporte();
            }
        }
        return total;
    }
}
