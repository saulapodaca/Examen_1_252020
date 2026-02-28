package control;

//@author SAUL ISAAC APODACA BALDENEGRO 00000252020

import modelo.IControlModelo;


public class ControlRetirarDinero implements IControlRetirarDinero{

    private IControlModelo modelo;
    
    public ControlRetirarDinero (IControlModelo modelo){
        this.modelo = modelo;
    }
    
    @Override
    public void seleccionarCantidadRetirar(int cantidad) {
        modelo.seleccionarCantidadRetirar(cantidad);
    }

    @Override
    public void realizarRetiro() {
        modelo.realizarRetiro();
    }

    @Override
    public void iniciarOperacion() {
        modelo.iniciarOperacion();
    }

}
