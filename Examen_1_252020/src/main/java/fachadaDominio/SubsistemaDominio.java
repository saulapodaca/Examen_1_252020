package fachadaDominio;

//@author SAUL ISAAC APODACA BALDENEGRO 00000252020

import dominio.Cajero;
import dominio.Cuenta;
import dominio.Retiro;
import dtos.CuentaDTO;


public class SubsistemaDominio implements ISubsistemaDominio {

    private Cajero cajero;
    private Cuenta cuenta;

    public SubsistemaDominio() {
        cajero = new Cajero();
        cuenta = new Cuenta();
    }

    @Override
    public float calcularComision(float cantidad) {
        return cajero.calcularComision(cantidad);
    }

    @Override
    public void retirarDinero(CuentaDTO cuentaDTO, float cantidad) {

        float comision = cajero.calcularComision(cantidad);
        float total = cantidad + comision;

        boolean exito = cuenta.retirarDinero(total);

        if (exito) {
            Retiro retiro = new Retiro(cuentaDTO, cantidad, comision);
        } else {
            throw new IllegalArgumentException("Saldo insuficiente");
        }
    }

    @Override
    public CuentaDTO obtenerCuenta() {
        return cuenta.obtenerCuenta();
    }

}
