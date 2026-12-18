package tipos;

public class Punto {
	private Double x;
	private Double y;
	public Punto(Double x, Double y) {
		this.x = x;
		this.y = y;
	}
	
	//Constructor por defecto
	public Punto() {
		this(0.0, 0.0);
		//Es lo mismo ↓ 
		//this.x = 0.0;
		//this.y ) 0.0;
	}
	
	public Double getX() {
		return x;
	}
	public void setX(Double x) {
		this.x = x;
	}
	public Double getY() {
		return y;
	}
	public void setY(Double y) {
		this.y = y;
	}
	
	@Override
	public String toString() {
	    return "(" + this.getX() + ", " + this.getY() + ")";
	}
	public Double distanciaA(Punto p) {
		Double cateto1 = this.x - p.x;
		Double cateto2 = this.y - p.y;
		
		Double distanciaEuclidea = Math.sqrt(cateto1*cateto1 + cateto2*cateto2);
		return distanciaEuclidea;
	}
}
