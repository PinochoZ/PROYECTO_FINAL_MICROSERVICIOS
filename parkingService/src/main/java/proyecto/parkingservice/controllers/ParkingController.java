package proyecto.parkingservice.controllers;

import jakarta.ws.rs.Consumes;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.HeaderParam;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;

import proyecto.parkingservice.dto.EntryRequest;
import proyecto.parkingservice.dto.ExitRequest;
import proyecto.parkingservice.dto.ParkingResponse;
import proyecto.parkingservice.services.ParkingService;
import proyecto.parkingservice.utils.JwtUtils;

@Path("/parking")
public class ParkingController {

    private final ParkingService service =
            new ParkingService();

    private Response validarToken(String authHeader) {

        if (authHeader == null ||
                !authHeader.startsWith("Bearer ")) {

            return Response.status(
                    Response.Status.UNAUTHORIZED)
                    .entity(
                            new ParkingResponse(
                                    true,
                                    "Token requerido"))
                    .build();
        }

        String token =
                authHeader.substring(7);

        if (!JwtUtils.validateToken(token)) {

            return Response.status(
                    Response.Status.UNAUTHORIZED)
                    .entity(
                            new ParkingResponse(
                                    true,
                                    "Token invalido"))
                    .build();
        }

        return null;
    }

    @GET
    @Path("/spaces")
    @Produces(MediaType.APPLICATION_JSON)
    public Response getAvailableSpaces(
            @HeaderParam("Authorization")
            String authHeader) {

        Response auth =
                validarToken(authHeader);

        if (auth != null) {
            return auth;
        }

        try {

            return Response.ok(
                    service.getAvailableSpaces())
                    .build();

        } catch (Exception e) {

            return Response.status(400)
                    .entity(
                            new ParkingResponse(
                                    true,
                                    e.getMessage()))
                    .build();
        }
    }

    @POST
    @Path("/entry")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    public Response registerEntry(
            @HeaderParam("Authorization")
            String authHeader,
            EntryRequest request) {

        Response auth =
                validarToken(authHeader);

        if (auth != null) {
            return auth;
        }

        try {

            return Response.ok(
                    service.registerEntry(
                            request,
                            authHeader))
                    .build();

        } catch (Exception e) {

            return Response.status(400)
                    .entity(
                            new ParkingResponse(
                                    true,
                                    e.getMessage()))
                    .build();
        }
    }

    @POST
    @Path("/exit")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    public Response registerExit(
            @HeaderParam("Authorization")
            String authHeader,
            ExitRequest request) {

        Response auth =
                validarToken(authHeader);

        if (auth != null) {
            return auth;
        }

        try {

            return Response.ok(
                    service.registerExit(
                            request,
                            authHeader))
                    .build();

        } catch (Exception e) {

            return Response.status(400)
                    .entity(
                            new ParkingResponse(
                                    true,
                                    e.getMessage()))
                    .build();
        }
    }

    @GET
    @Path("/test")
    @Produces(MediaType.TEXT_PLAIN)
    public String test() {
        return "OK";
    }
}