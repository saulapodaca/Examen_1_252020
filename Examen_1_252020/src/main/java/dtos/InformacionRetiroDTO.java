package dtos;

//@author SAUL ISAAC APODACA BALDENEGRO 00000252020

public class InformacionRetiroDTO {

    public float cantidadRetirar;
    public float comision;
    public float total;

    public InformacionRetiroDTO() {
    }

    public InformacionRetiroDTO(float cantidadRetirar, float comision) {
        this.cantidadRetirar = cantidadRetirar;
        this.comision = comision;
        this.total = cantidadRetirar + comision;
    }

    public float getCantidadRetirar() {
        return cantidadRetirar;
    }

    public void setCantidadRetirar(float cantidadRetirar) {
        this.cantidadRetirar = cantidadRetirar;
        this.total = cantidadRetirar + comision;
    }

    public float getComision() {
        return comision;
    }

    public void setComision(float comision) {
        this.comision = comision;
        this.total = cantidadRetirar + comision;
    }

    public float getTotal() {
        return total;
    }
    
}
