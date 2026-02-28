/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package fachadaDominio;

import dtos.CuentaDTO;

/**
 *
 * @author saula
 */
public interface ISubsistemaDominio {

    public float calcularComision(float cantidad);

    public void retirarDinero(CuentaDTO cuenta, float cantidad);
    
    public CuentaDTO obtenerCuenta();
}
