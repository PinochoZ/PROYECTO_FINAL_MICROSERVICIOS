package proyecto.parkingservice.dto;

public class SpaceResponse {

    private Integer idEspacio;
    private String claveEspacio;
    private String tipo;

    public SpaceResponse() {
    }

    public SpaceResponse(
            Integer idEspacio,
            String claveEspacio,
            String tipo) {
        this.idEspacio = idEspacio;
        this.claveEspacio = claveEspacio;
        this.tipo = tipo;
    }

    public Integer getIdEspacio() {
        return idEspacio;
    }

    public void setIdEspacio(Integer idEspacio) {
        this.idEspacio = idEspacio;
    }

    public String getClaveEspacio() {
        return claveEspacio;
    }

    public void setClaveEspacio(String claveEspacio) {
        this.claveEspacio = claveEspacio;
    }

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }
}