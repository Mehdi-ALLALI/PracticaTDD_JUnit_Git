package Bank;

public class Movimiento {
	  public double importe;     
	    public char signo;         
	    public String detalle;     

	    public Movimiento(double importe, char signo, String detalle) {
	        this.importe = importe;
	        this.signo = signo;
	        this.detalle = detalle;
	    }
}
