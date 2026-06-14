package proyecto.parkingservice.dto;

import com.fasterxml.jackson.annotation.JsonFormat;
import java.math.BigDecimal;
import java.sql.Timestamp;

public class EntryResponse {

    private Integer idMovimiento;
    private Integer idEspacio;

    @JsonFormat(
            shape = JsonFormat.Shape.STRING,
            pattern = "yyyy-MM-dd HH:mm:ss")
    private Timestamp tiempoEntrada;

    private BigDecimal tarifaHora;

    public EntryResponse() {
    }

    public EntryResponse(
            Integer idMovimiento,
            Timestamp tiempoEntrada,
            Integer idEspacio,
            BigDecimal tarifaHora) {
        this.idMovimiento = idMovimiento;
        this.tiempoEntrada = tiempoEntrada;
        this.idEspacio = idEspacio;
        this.tarifaHora = tarifaHora;
    }

    public Integer getIdMovimiento() {
        return idMovimiento;
    }

    public void setIdMovimiento(Integer idMovimiento) {
        this.idMovimiento = idMovimiento;
    }

    public Timestamp getTiempoEntrada() {
        return tiempoEntrada;
    }

    public void setTiempoEntrada(Timestamp tiempoEntrada) {
        this.tiempoEntrada = tiempoEntrada;
    }

    public Integer getIdEspacio() {
        return idEspacio;
    }

    public void setIdEspacio(Integer idEspacio) {
        this.idEspacio = idEspacio;
    }

    public BigDecimal getTarifaHora() {
        return tarifaHora;
    }

    public void setTarifaHora(BigDecimal tarifaHora) {
        this.tarifaHora = tarifaHora;
    }
}