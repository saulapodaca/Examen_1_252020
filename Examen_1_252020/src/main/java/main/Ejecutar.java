package main;

//@author SAUL ISAAC APODACA BALDENEGRO 00000252020

import control.ControlRetirarDinero;
import modelo.ModeloRetirarDinero;
import vista.RetirarDineroVista;

public class Ejecutar {

    public static void main(String[] args) {
        ModeloRetirarDinero modelo = new ModeloRetirarDinero();
        ControlRetirarDinero control = new ControlRetirarDinero(modelo);
        RetirarDineroVista vista = new RetirarDineroVista(control);

        modelo.agregarSuscriptor(vista);
        vista.setVisible(true);
    }

}
