package proyecto.vehicleservice.dto;

public class VehicleResponse {

    private boolean error;
    private String mensaje;

    public VehicleResponse() {
    }

    public VehicleResponse(boolean error, String mensaje) {
        this.error = error;
        this.mensaje = mensaje;
    }

    public boolean isError() {
        return error;
    }

    public void setError(boolean error) {
        this.error = error;
    }

    public String getMensaje() {
        return mensaje;
    }

    public void setMensaje(String mensaje) {
        this.mensaje = mensaje;
    }
}