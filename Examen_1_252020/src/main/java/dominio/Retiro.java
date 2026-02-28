package dominio;

//@author SAUL ISAAC APODACA BALDENEGRO 00000252020
import dtos.CuentaDTO;
import java.time.LocalDateTime;

public class Retiro {

    private CuentaDTO cuenta;
    private float cantidad;
    private float comision;
    private LocalDateTime fecha;

    public Retiro(CuentaDTO cuenta, float cantidad, float comision) {
        this.cuenta = cuenta;
        this.cantidad = cantidad;
        this.comision = comision;
        this.fecha = LocalDateTime.now();
    }
}
