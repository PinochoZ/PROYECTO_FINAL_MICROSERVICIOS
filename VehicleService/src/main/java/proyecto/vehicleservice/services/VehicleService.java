package proyecto.vehicleservice.services;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.util.List;
import proyecto.vehicleservice.dto.StatusRequest;
import proyecto.vehicleservice.dto.VehicleRequest;
import proyecto.vehicleservice.dto.VehicleResponse;
import proyecto.vehicleservice.dto.VehicleValidationResponse;
import proyecto.vehicleservice.model.pojos.Vehicle;
import proyecto.vehicleservice.repositories.VehicleRepository;

public class VehicleService {

    private final VehicleRepository repository =
            new VehicleRepository();

    public List<Vehicle> getVehiclesByUser(
            Integer idUsuario)
            throws Exception {

        if (idUsuario == null) {
            throw new Exception(
                    "idUsuario es obligatorio");
        }

        return repository.findByUser(idUsuario);
    }

    public VehicleResponse saveVehicle(
            VehicleRequest request,
            String token)
            throws Exception {

        if (request == null) {
            throw new Exception(
                    "Datos obligatorios");
        }

        if (request.getIdUsuario() == null) {
            throw new Exception(
                    "idUsuario obligatorio");
        }

        if (request.getIdModelo() == null) {
            throw new Exception(
                    "idModelo obligatorio");
        }

        if (request.getPlaca() == null
                || request.getPlaca().trim().isEmpty()) {
            throw new Exception(
                    "placa obligatoria");
        }

        if (request.getColor() == null
                || request.getColor().trim().isEmpty()) {
            throw new Exception(
                    "color obligatorio");
        }

        if (request.getAnio() == null) {
            throw new Exception(
                    "anio obligatorio");
        }

        if (request.getDescripcion() == null
                || request.getDescripcion().trim().isEmpty()) {
            throw new Exception(
                    "descripcion obligatoria");
        }

        // Tamaños máximos
        if (request.getPlaca().length() > 7) {
            throw new Exception(
                    "La placa no puede exceder 7 caracteres");
        }

        if (request.getColor().length() > 20) {
            throw new Exception(
                    "El color no puede exceder 20 caracteres");
        }

        if (request.getDescripcion().length() > 255) {
            throw new Exception(
                    "La descripcion no puede exceder 255 caracteres");
        }

        // Placa única
        if (repository.countByPlaca(
                request.getPlaca()) > 0) {

            throw new Exception(
                    "La placa ya existe");
        }

        // Máximo 4 activos
        if (repository.countActiveVehicles(
                request.getIdUsuario()) >= 4) {

            throw new Exception(
                    "Solo puede tener 4 vehiculos activos");
        }
        
        if (!validarUsuarioActivo(
                request.getIdUsuario(),
                token)) {

            throw new Exception(
                    "Usuario inexistente o inactivo");
        }

        repository.insert(request);

        return new VehicleResponse(
                false,
                "Vehiculo registrado correctamente");
    }

    public VehicleResponse updateVehicle(
            VehicleRequest request,
            String token)
            throws Exception {

        if (request == null) {
            throw new Exception(
                    "Datos obligatorios");
        }

        if (request.getIdUsuario() == null) {
            throw new Exception(
                    "idUsuario obligatorio");
        }

        if (request.getIdVehiculo() == null) {
            throw new Exception(
                    "idVehiculo obligatorio");
        }

        if (request.getIdModelo() == null) {
            throw new Exception(
                    "idModelo obligatorio");
        }

        if (request.getPlaca() == null
                || request.getPlaca().isBlank()) {
            throw new Exception(
                    "placa obligatoria");
        }

        if (request.getColor() == null
                || request.getColor().isBlank()) {
            throw new Exception(
                    "color obligatorio");
        }

        if (request.getAnio() == null) {
            throw new Exception(
                    "anio obligatorio");
        }

        if (request.getDescripcion() == null
                || request.getDescripcion().isBlank()) {
            throw new Exception(
                    "descripcion obligatoria");
        }

        // Validar propietario
        if (!repository.vehicleBelongsToUser(
                request.getIdVehiculo(),
                request.getIdUsuario())) {

            throw new Exception(
                    "El vehiculo no pertenece al usuario");
        }

        // Tamaños
        if (request.getPlaca().length() > 7) {
            throw new Exception(
                    "La placa no puede exceder 7 caracteres");
        }

        if (request.getColor().length() > 20) {
            throw new Exception(
                    "El color no puede exceder 20 caracteres");
        }

        if (request.getDescripcion().length() > 255) {
            throw new Exception(
                    "La descripcion no puede exceder 255 caracteres");
        }

        // Placa duplicada
        if (repository.countByPlacaUpdate(
                request.getIdVehiculo(),
                request.getPlaca()) > 0) {

            throw new Exception(
                    "La placa ya existe");
        }
        
        if (!validarUsuarioActivo(
                request.getIdUsuario(),
                token)) {

            throw new Exception(
                    "Usuario inexistente o inactivo");
        }

        repository.update(request);

        return new VehicleResponse(
                false,
                "Vehiculo actualizado correctamente");
    }

    public VehicleResponse updateStatus(
            StatusRequest request,
            String token)
            throws Exception {

        if (request == null) {
            throw new Exception(
                    "Datos obligatorios");
        }

        if (request.getIdUsuario() == null) {
            throw new Exception(
                    "idUsuario obligatorio");
        }

        if (request.getIdVehiculo() == null) {
            throw new Exception(
                    "idVehiculo obligatorio");
        }

        if (request.getEstatus() == null) {
            throw new Exception(
                    "estatus obligatorio");
        }

        if (!repository.vehicleBelongsToUser(
                request.getIdVehiculo(),
                request.getIdUsuario())) {

            throw new Exception(
                    "El vehiculo no pertenece al usuario");
        }
        
        if (!validarUsuarioActivo(
                request.getIdUsuario(),
                token)) {

            throw new Exception(
                    "Usuario inexistente o inactivo");
        }

        repository.updateStatus(request);

        return new VehicleResponse(
                false,
                "Estatus actualizado correctamente");
    }
    
    private boolean validarUsuarioActivo(
            Integer idUsuario,
            String token) {

        try {

            HttpClient client =
                    HttpClient.newHttpClient();

            HttpRequest request =
                    HttpRequest.newBuilder()
                            .uri(
                                URI.create(
                                  "http://localhost:3001/users/validate/"
                                  + idUsuario))
                            .header(
                                "Authorization",
                                token)
                            .GET()
                            .build();

            HttpResponse<String> response =
                    client.send(
                        request,
                        HttpResponse.BodyHandlers.ofString());

            return response.body()
                    .contains("\"valido\":true");

        } catch (Exception e) {
            return false;
        }
    }
    
    public VehicleValidationResponse validateVehicle(
            Integer idUsuario,
            String placa,
            String token)
            throws Exception {

        if (idUsuario == null) {
            throw new Exception(
                    "idUsuario obligatorio");
        }

        if (placa == null ||
                placa.trim().isEmpty()) {
            throw new Exception(
                    "placa obligatoria");
        }

        if (!validarUsuarioActivo(
                idUsuario,
                token)) {
            return new VehicleValidationResponse(
                    false,
                    "Usuario inexistente o inactivo",
                    null);
        }

        Vehicle vehiculo =
                repository.findByPlate(placa);

        if (vehiculo == null) {
            return new VehicleValidationResponse(
                    false,
                    "Vehiculo no existe",
                    null);
        }

        if (vehiculo.getEstatus() != 1) {
            return new VehicleValidationResponse(
                    false,
                    "Vehiculo inactivo",
                    null);
        }

        if (!vehiculo.getIdUsuario()
                .equals(idUsuario)) {
            return new VehicleValidationResponse(
                    false,
                    "El vehiculo no pertenece al usuario",
                    null);
        }

        return new VehicleValidationResponse(
                true,
                "Vehiculo valido",
                vehiculo.getIdVehiculo());
    }
    
    public Integer countActiveVehiclesByUser(
            Integer idUsuario)
            throws Exception {

        if(idUsuario == null){
            throw new Exception(
                    "idUsuario obligatorio");
        }

        return repository.countActiveVehicles(
                idUsuario);
    }
    
}