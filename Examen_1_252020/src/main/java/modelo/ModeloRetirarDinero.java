package modelo;

//@author SAUL ISAAC APODACA BALDENEGRO 00000252020

import dtos.CuentaDTO;
import dtos.InformacionRetiroDTO;
import fachadaDominio.ISubsistemaDominio;
import fachadaDominio.SubsistemaDominio;
import java.util.ArrayList;
import java.util.List;
import vista.ISuscriptor;


public class ModeloRetirarDinero implements IControlModelo, IModeloVista{
    
    private List<ISuscriptor> suscriptores = new ArrayList<>();
    private ISubsistemaDominio dominio;
    private CuentaDTO cuenta;
    private String mensaje;
    private InformacionRetiroDTO infoRetiro;
    private boolean retiroHecho;

    public ModeloRetirarDinero() {
        this.dominio = new SubsistemaDominio();
    }
    
    

    @Override
    public void seleccionarCantidadRetirar(int cantidad) {
        if (infoRetiro == null) {
            infoRetiro = new InformacionRetiroDTO();
        }
        infoRetiro.setCantidadRetirar(cantidad);
        infoRetiro.setComision(dominio.calcularComision(cantidad));
        retiroHecho = false;
        notificarSuscriptores();
    }

    @Override
    public void realizarRetiro() {
        try {
            dominio.retirarDinero(cuenta, infoRetiro.getCantidadRetirar());
            retiroHecho = true;
            mensaje = "Retiro exitoso";
        } catch (IllegalArgumentException e) {
            retiroHecho = false;
            mensaje = e.getMessage();
        }
        notificarSuscriptores();
    }

    @Override
    public void iniciarOperacion() {
        infoRetiro = new InformacionRetiroDTO();
        cuenta = dominio.obtenerCuenta();
        retiroHecho = false;
        mensaje = "";
        notificarSuscriptores();
    }

    @Override
    public CuentaDTO getaCuenta() {
        return cuenta;
    }

    @Override
    public InformacionRetiroDTO getInformacionRetiro() {
        return infoRetiro;
    }

    @Override
    public String getMensaje() {
        return mensaje;
    }

    @Override
    public boolean isRetiroHecho() {
        return retiroHecho;
    }

    public void agregarSuscriptor(ISuscriptor s) {
        suscriptores.add(s);
    }

    public void removerSuscriptor(ISuscriptor s) {
        suscriptores.remove(s);
    }

    private void notificarSuscriptores() {
        for (ISuscriptor s : suscriptores) {
            s.update(this);
        }
    }

}
