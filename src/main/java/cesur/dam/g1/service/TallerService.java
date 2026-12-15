package cesur.dam.g1.service;

import cesur.dam.g1.models.Vehiculo;
import cesur.dam.g1.repository.VehiculoRepository;

import java.util.List;

public class TallerService {

    public static final List<String> TIPOS = List.of("Turismo", "Furgoneta", "Moto");

    private final VehiculoRepository vehiculoRepo;

    public TallerService() {
        this.vehiculoRepo = new VehiculoRepository();
    }

    public List<Vehiculo> listarVehiculos() {
        return vehiculoRepo.findAll();
    }
}
