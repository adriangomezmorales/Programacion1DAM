package tipos;

import java.util.ArrayList;
import java.util.List;

public class Ludoteca {
	private String nombre;
	private List<Videojuegos> videojuegos;
	
	
	public Ludoteca(String nombre, List<Videojuegos> videojuegos) {
		this.nombre = nombre;
		this.videojuegos = videojuegos;
	}

	public String getNombre() {
		return nombre;
	}
	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

	public void setVideojuegos(List<Videojuegos> videojuegos) {
		this.videojuegos = videojuegos;
	}
	
	public List<Videojuegos> getVideojuegos(){
		List<Videojuegos> copyVideojuegos = this.videojuegos;
		return copyVideojuegos;
	}
	
	
	public Videojuegos buscarVideojuego(String codigo) {
		Videojuegos Videojuego = null;
		for (Videojuegos juego : videojuegos) {
			if(juego.getCodigo().equals(codigo)) {
				Videojuego = juego;
				break;
			}
		}
		return Videojuego;
	}
	public Boolean agregarVideojuego(Videojuegos juego) {
		Boolean res = false;
		
		if(!juego.equals(null) && buscarVideojuego(juego.getCodigo()).equals(null)) {
			res = true;
			this.videojuegos.add(juego);
		}
		
		return res;
	}
	
	public Integer contarVideojuegos() {
		Integer total = this.videojuegos.size();
		return total;
	}

	public List<Videojuegos> obtenerPendientes(){
		
		List<Videojuegos> juegosPendientes = new ArrayList<>();;
		
		for (Videojuegos juego : this.videojuegos) {
			if(!juego.isCompletado()) {
				juegosPendientes.add(juego);
			}
		}
		return juegosPendientes;
	}
	public Videojuegos masJugado() {
		
		for (Videojuegos juego : videojuegos) {
			
		}
	}
	

	
}
