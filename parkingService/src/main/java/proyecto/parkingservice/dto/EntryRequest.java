package proyecto.parkingservice.dto;

public class EntryRequest {

    
    private Integer idUsuario;
    private String placa;
    private Integer idEspacio;

    public EntryRequest() {
    }

    public Integer getIdUsuario() {
        return idUsuario;
    }

    public void setidUsuario(Integer idUsuario) {
        this.idUsuario = idUsuario;
    }

    public String getPlaca() {
        return placa;
    }

    public void setPlaca(String placa) {
        this.placa = placa;
    }

    public Integer getIdEspacio() {
        return idEspacio;
    }

    public void setIdEspacio(Integer idEspacio) {
        this.idEspacio = idEspacio;
    }
}