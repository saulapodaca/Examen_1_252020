/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package modelo;

import dtos.CuentaDTO;
import dtos.InformacionRetiroDTO;

/**
 *
 * @author saula
 */
public interface IModeloVista {
    
    public CuentaDTO getaCuenta();
    
    public InformacionRetiroDTO getInformacionRetiro();
    
    public String getMensaje();
    
    public boolean isRetiroHecho();
    
}
