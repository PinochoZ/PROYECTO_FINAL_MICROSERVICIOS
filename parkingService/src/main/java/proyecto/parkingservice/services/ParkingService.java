package proyecto.parkingservice.services;

import java.math.BigDecimal;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.sql.Timestamp;
import java.time.Duration;
import java.time.LocalDateTime;
import java.util.List;
import com.fasterxml.jackson.databind.ObjectMapper;

import proyecto.parkingservice.dto.EntryRequest;
import proyecto.parkingservice.dto.EntryResponse;
import proyecto.parkingservice.dto.ExitRequest;
import proyecto.parkingservice.dto.ExitResponse;
import proyecto.parkingservice.dto.ParkingResponse;
import proyecto.parkingservice.dto.UserValidationResponse;
import proyecto.parkingservice.dto.VehicleValidationResponse;
import proyecto.parkingservice.model.pojos.Movement;
import proyecto.parkingservice.model.pojos.Space;
import proyecto.parkingservice.repositories.ParkingRepository;

public class ParkingService {

    private final ParkingRepository repository =
            new ParkingRepository();

    public List<Space> getAvailableSpaces()
            throws Exception {

        return repository.findAvailableSpaces();
    }

    public EntryResponse registerEntry(
            EntryRequest request,
            String authHeader)
            throws Exception {

        if(request == null){
            throw new Exception("Datos obligatorios");
        }

        if(request.getIdUsuario() == null){
            throw new Exception("idUsuario obligatorio");
        }

        if(request.getPlaca() == null ||
                request.getPlaca().isBlank()){
            throw new Exception("placa obligatoria");
        }

        if(request.getIdEspacio() == null){
            throw new Exception("idEspacio obligatorio");
        }

        UserValidationResponse usuario =
        validarUsuario(
                request.getIdUsuario(),
                authHeader);

        if(!usuario.getValido()){
            throw new Exception(
                    "Usuario inexistente o inactivo");
        }
        

        VehicleValidationResponse vehiculo =
            validarVehiculo(
                    request.getIdUsuario(),
                    request.getPlaca(),
                    authHeader);

        if(!vehiculo.getValido()){
            throw new Exception(
                    vehiculo.getMensaje());
        }
        
        if(repository.spaceExists(
                request.getIdEspacio()) == 0){
            throw new Exception(
                    "El espacio no existe");
        }

        if(repository.isSpaceAvailable(
                request.getIdEspacio()) == 0){
            throw new Exception(
                    "El espacio no esta disponible");
        }
        
        Integer totalVehiculos =
                contarVehiculosUsuario(
                        request.getIdUsuario(),
                        authHeader);

        if(totalVehiculos > 2){
            throw new Exception(
                    "El usuario excede el limite de vehiculos permitidos");
        }

        Movement activo =
                repository.findActiveMovementByVehicle(
                    vehiculo.getIdVehiculo());

        if(activo != null){
            throw new Exception(
                    "El vehiculo ya se encuentra dentro");
        }

        Movement movement = new Movement();

        movement.setIdVehiculo(
                vehiculo.getIdVehiculo());

        movement.setIdEspacio(
                request.getIdEspacio());
        
        movement.setTarifaHora(
            new BigDecimal("20.00"));

        movement.setTiempoEntrada(
                Timestamp.valueOf(
                        LocalDateTime.now()));

        movement.setTiempoCreacion(
                Timestamp.valueOf(
                        LocalDateTime.now()));

        repository.insertMovement(movement);

        repository.occupySpace(
                request.getIdEspacio());

        return new EntryResponse(
                movement.getIdMovimiento(),
                movement.getTiempoEntrada(),
                movement.getIdEspacio(),
                movement.getTarifaHora()
        );
    }

    public ExitResponse registerExit(
            ExitRequest request,
            String authHeader)
            throws Exception {

        if(request == null){
            throw new Exception(
                    "Datos obligatorios");
        }

        if(request.getIdUsuario() == null){
            throw new Exception(
                    "idUsuario obligatorio");
        }

        if(request.getPlaca() == null ||
                request.getPlaca().isBlank()){
            throw new Exception(
                    "placa obligatoria");
        }

        UserValidationResponse usuario =
                validarUsuario(
                        request.getIdUsuario(),
                        authHeader);

        if(!usuario.getValido()){
            throw new Exception(
                    "Usuario inexistente o inactivo");
        }

        VehicleValidationResponse vehiculo =
                validarVehiculo(
                        request.getIdUsuario(),
                        request.getPlaca(),
                        authHeader);

        if(!vehiculo.getValido()){
            throw new Exception(
                    vehiculo.getMensaje());
        }

        Movement movement =
                repository.findActiveMovementByVehicle(
                        vehiculo.getIdVehiculo());

        if(movement == null){
            throw new Exception(
                    "No existe una entrada activa");
        }

        LocalDateTime entrada =
                movement.getTiempoEntrada()
                        .toLocalDateTime();

        LocalDateTime salida =
                LocalDateTime.now();

        long minutos =
                Duration.between(
                        entrada,
                        salida)
                        .toMinutes();

        int horas =
                (int) Math.ceil(
                        minutos / 60.0);

        BigDecimal costo =
                movement.getTarifaHora()
                        .multiply(
                                BigDecimal.valueOf(
                                        horas));

        movement.setTiempoSalida(
                Timestamp.valueOf(
                        salida));

        movement.setMinutosEstacionado(
                (int) minutos);

        movement.setHorasCobradas(
                horas);

        movement.setCostoTotal(
                costo);

        movement.setTiempoActualizacion(
                Timestamp.valueOf(
                        salida));

        repository.updateExitMovement(
                movement);

        repository.releaseSpace(
                movement.getIdEspacio());

        ExitResponse response =
                new ExitResponse();

        response.setIdMovimiento(
                movement.getIdMovimiento());

        response.setTiempoEntrada(
                movement.getTiempoEntrada());

        response.setTiempoSalida(
                movement.getTiempoSalida());

        response.setIdEspacio(
                movement.getIdEspacio());

        response.setTarifaHora(
                movement.getTarifaHora());

        response.setCostoTotal(
                movement.getCostoTotal());

        response.setHorasCobradas(
                movement.getHorasCobradas());

        return response;
    }
    
    private UserValidationResponse validarUsuario(
            Integer idUsuario,
            String authHeader) {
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
                            authHeader)
                        .GET()
                        .build();

            HttpResponse<String> response =
                    client.send(
                        request,
                        HttpResponse.BodyHandlers.ofString());

            ObjectMapper mapper =
                    new ObjectMapper();

            return mapper.readValue(
                    response.body(),
                    UserValidationResponse.class);

        } catch (Exception e) {

            UserValidationResponse error =
                    new UserValidationResponse();

            error.setValido(false);
            error.setMensaje(
                    "Error al validar usuario");

            return error;
        }
    }

    private VehicleValidationResponse validarVehiculo(
            Integer idUsuario,
            String placa,
            String authHeader) {

        try {

            HttpClient client =
                    HttpClient.newHttpClient();

            HttpRequest request =
                    HttpRequest.newBuilder()
                            .uri(
                                URI.create(
                                    "http://localhost:9090/VehicleService/api/vehicles/validate/"
                                    + idUsuario
                                    + "/"
                                    + placa))
                            .header(
                                "Authorization",
                                authHeader)
                            .GET()
                            .build();

            HttpResponse<String> response =
                    client.send(
                        request,
                        HttpResponse.BodyHandlers.ofString());

            ObjectMapper mapper =
                    new ObjectMapper();

            return mapper.readValue(
                    response.body(),
                    VehicleValidationResponse.class);

        } catch (Exception e) {

            VehicleValidationResponse error =
                    new VehicleValidationResponse();

            error.setValido(false);
            error.setMensaje(
                    "Error al validar vehiculo");

            return error;
        }
    }
    
    private Integer contarVehiculosUsuario(
            Integer idUsuario,
            String authHeader) {

        try {

            HttpClient client =
                    HttpClient.newHttpClient();

            HttpRequest request =
                    HttpRequest.newBuilder()
                            .uri(
                                URI.create(
                                  "http://localhost:9090/VehicleService/api/vehicles/count/"
                                  + idUsuario))
                            .header(
                                "Authorization",
                                authHeader)
                            .GET()
                            .build();

            HttpResponse<String> response =
                    client.send(
                        request,
                        HttpResponse.BodyHandlers.ofString());

            return Integer.valueOf(
                    response.body());

        } catch(Exception e){
            return 0;
        }
    }
}