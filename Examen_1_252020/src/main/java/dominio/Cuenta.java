package dominio;

//@author SAUL ISAAC APODACA BALDENEGRO 00000252020

import dtos.CuentaDTO;


public class Cuenta {
    
    private String nombreCliente;
    private String numeroCuenta;
    private float dineroCuenta;

    public Cuenta() {
        this.nombreCliente = "Saul Apodaca";
        this.numeroCuenta = "1234 1234 1234 1234";
        this.dineroCuenta = 3500f;
    }

    public CuentaDTO obtenerCuenta() {
        return new CuentaDTO(nombreCliente, numeroCuenta);
    }

    public boolean retirarDinero (float cantidad){
        if(cantidad<=dineroCuenta){
            dineroCuenta -= cantidad;
            return true;
        } else {
            return false;
        }
    }
    
}
