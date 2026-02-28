package dtos;

//@author SAUL ISAAC APODACA BALDENEGRO 00000252020

public class CuentaDTO {

    private String nombreCliente;
    private String numeroCuenta;

    public CuentaDTO() {
    }

    public CuentaDTO(String nombreCliente, String numeroCuenta) {
        this.nombreCliente = nombreCliente;
        this.numeroCuenta = numeroCuenta;
    }

    public String getNombreCliente() {
        return nombreCliente;
    }

    public void setNombreCliente(String nombreCliente) {
        this.nombreCliente = nombreCliente;
    }

    public String getNumeroCuenta() {
        return numeroCuenta;
    }

    public void setNumeroCuenta(String numeroCuenta) {
        this.numeroCuenta = numeroCuenta;
    }

}
