package proyecto.parkingservice.dto;

public class UserValidationResponse {

    private Boolean valido;
    private String mensaje;
    private Integer idUsuario;

    public UserValidationResponse() {
    }

    public UserValidationResponse(
            Boolean valido,
            String mensaje,
            Integer idUsuario) {
        this.valido = valido;
        this.mensaje = mensaje;
        this.idUsuario = idUsuario;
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

    public Integer getIdUsuario() {
        return idUsuario;
    }

    public void setIdUsuario(Integer idUsuario) {
        this.idUsuario = idUsuario;
    }
}