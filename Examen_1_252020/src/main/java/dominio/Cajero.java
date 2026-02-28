package dominio;

//@author SAUL ISAAC APODACA BALDENEGRO 00000252020

public class Cajero {
    
    private final float COMISION_POR_RETIRO = 0.1f;

    public Cajero() {
    }
    
    public float calcularComision(float cantidad){
        return cantidad * COMISION_POR_RETIRO;
    }
}
