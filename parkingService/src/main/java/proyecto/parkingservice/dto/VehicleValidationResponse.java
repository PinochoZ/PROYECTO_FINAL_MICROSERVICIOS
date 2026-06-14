package proyecto.parkingservice.dto;

public class VehicleValidationResponse {

    private Boolean valido;
    private String mensaje;
    private Integer idVehiculo;

    public VehicleValidationResponse() {
    }

    public VehicleValidationResponse(
            Boolean valido,
            String mensaje,
            Integer idVehiculo) {
        this.valido = valido;
        this.mensaje = mensaje;
        this.idVehiculo = idVehiculo;
    }

    public Boolean getValido() {
        return valido;
    }

    public void setValido(Boolean valido) {
        this.valido = valido;
    }

    public String getMensaje() {
        return mensaje;
    }

    public void setMensaje(String mensaje) {
        this.mensaje = mensaje;
    }

    public Integer getIdVehiculo() {
        return idVehiculo;
    }

    public void setIdVehiculo(Integer idVehiculo) {
        this.idVehiculo = idVehiculo;
    }
}