package proyecto.vehicleservice.controllers;

import io.jsonwebtoken.Claims;
import jakarta.ws.rs.Consumes;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.HeaderParam;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.PathParam;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import proyecto.vehicleservice.dto.StatusRequest;
import proyecto.vehicleservice.dto.VehicleRequest;
import proyecto.vehicleservice.dto.VehicleResponse;
import proyecto.vehicleservice.services.VehicleService;
import proyecto.vehicleservice.utils.JwtUtils;

@Path("/vehicles")
public class VehicleController {

    private final VehicleService service =
            new VehicleService();

    private Response validarToken(String authHeader) {

        if (authHeader == null ||
                !authHeader.startsWith("Bearer ")) {

            return Response
                    .status(Response.Status.UNAUTHORIZED)
                    .entity(
                            new VehicleResponse(
                                    true,
                                    "Token requerido"))
                    .build();
        }

        String token = authHeader.substring(7);

        if (!JwtUtils.validateToken(token)) {
            return Response
                    .status(Response.Status.UNAUTHORIZED)
                    .entity(
                            new VehicleResponse(
                                    true,
                                    "Token invalido"))
                    .build();
        }

        return null;
    }

    private Integer obtenerIdUsuarioToken(
            String authHeader) {

        String token = authHeader.substring(7);

        Claims claims =
                JwtUtils.getClaims(token);

        return ((Number) claims.get("idUsuario"))
                .intValue();
    }

    @GET
    @Path("/{idUsuario}")
    @Produces(MediaType.APPLICATION_JSON)
    public Response getVehicles(
            @HeaderParam("Authorization")
            String authHeader,

            @PathParam("idUsuario")
            Integer idUsuario) {

        Response auth =
                validarToken(authHeader);

        if (auth != null) {
            return auth;
        }

        Integer idUsuarioToken =
                obtenerIdUsuarioToken(authHeader);

        if (!idUsuarioToken.equals(idUsuario)) {
            return Response
                    .status(Response.Status.UNAUTHORIZED)
                    .entity(
                            new VehicleResponse(
                                    true,
                                    "No puede consultar vehiculos de otro usuario"))
                    .build();
        }

        try {

            return Response.ok(
                    service.getVehiclesByUser(idUsuario))
                    .build();

        } catch (Exception e) {

            return Response.status(400)
                    .entity(
                            new VehicleResponse(
                                    true,
                                    e.getMessage()))
                    .build();
        }
    }

    @POST
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    public Response saveVehicle(
            @HeaderParam("Authorization")
            String authHeader,

            VehicleRequest request) {

        Response auth =
                validarToken(authHeader);

        if (auth != null) {
            return auth;
        }

        Integer idUsuarioToken =
                obtenerIdUsuarioToken(authHeader);

        request.setIdUsuario(idUsuarioToken);

        try {

            return Response.ok(
                    service.saveVehicle(
                    request,
                    authHeader))
                    .build();

        } catch (Exception e) {

            return Response.status(400)
                    .entity(
                            new VehicleResponse(
                                    true,
                                    e.getMessage()))
                    .build();
        }
    }

    @POST
    @Path("/update")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    public Response updateVehicle(
            @HeaderParam("Authorization")
            String authHeader,

            VehicleRequest request) {

        Response auth =
                validarToken(authHeader);

        if (auth != null) {
            return auth;
        }

        Integer idUsuarioToken =
                obtenerIdUsuarioToken(authHeader);

        request.setIdUsuario(idUsuarioToken);

        try {

            return Response.ok(
                    service.updateVehicle(
                    request,
                    authHeader))
                    .build();

        } catch (Exception e) {

            return Response.status(400)
                    .entity(
                            new VehicleResponse(
                                    true,
                                    e.getMessage()))
                    .build();
        }
    }

    @POST
    @Path("/status")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    public Response updateStatus(
            @HeaderParam("Authorization")
            String authHeader,

            StatusRequest request) {

        Response auth =
                validarToken(authHeader);

        if (auth != null) {
            return auth;
        }

        Integer idUsuarioToken =
                obtenerIdUsuarioToken(authHeader);

        request.setIdUsuario(idUsuarioToken);

        try {

            return Response.ok(
                    service.updateStatus(
                    request,
                    authHeader))
                    .build();

        } catch (Exception e) {

            return Response.status(400)
                    .entity(
                            new VehicleResponse(
                                    true,
                                    e.getMessage()))
                    .build();
        }
    }
    
    @GET
    @Path("/validate/{idUsuario}/{placa}")
    @Produces(MediaType.APPLICATION_JSON)
    public Response validateVehicle(
            @HeaderParam("Authorization") String authHeader,
            @PathParam("idUsuario") Integer idUsuario,
            @PathParam("placa") String placa) {

        Response auth = validarToken(authHeader);
        if (auth != null) {
            return auth;
        }

        try {
            return Response.ok(
                    service.validateVehicle(idUsuario, placa, authHeader))
                    .build();
        } catch (Exception e) {
            return Response.status(400)
                    .entity(new VehicleResponse(true, e.getMessage()))
                    .build();
        }
    }
    
    @GET
    @Path("/count/{idUsuario}")
    @Produces(MediaType.APPLICATION_JSON)
    public Response countVehicles(
            @HeaderParam("Authorization")
            String authHeader,
            @PathParam("idUsuario")
            Integer idUsuario) {

        Response auth =
                validarToken(authHeader);

        if(auth != null){
            return auth;
        }

        try{
            return Response.ok(
                    service.countActiveVehiclesByUser(
                            idUsuario))
                    .build();
        }catch(Exception e){
            return Response.status(400)
                    .entity(
                            new VehicleResponse(
                                    true,
                                    e.getMessage()))
                    .build();
        }
    }
}