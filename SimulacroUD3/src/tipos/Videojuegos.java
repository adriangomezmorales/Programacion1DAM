package tipos;

import java.util.Objects;

public class Videojuegos {
	private final String codigo;
	private String titulo;
	private Integer minutosJugados;
	private Boolean completado;
	
	public Videojuegos(String codigo, String titulo, int minutosJugados, boolean completado) {
		this.codigo = codigo;
		this.titulo = titulo;
		this.minutosJugados = minutosJugados;
		this.completado = completado;
	}

	public Videojuegos(String codigo, String titulo) {
		this.codigo = codigo;
		this.titulo = titulo;
		this.completado = false;
		this.minutosJugados = 0;
	}

	public String getTitulo() {
		return titulo;
	}

	public void setTitulo(String titulo) {
		this.titulo = titulo;
	}

	public int getMinutosJugados() {
		return minutosJugados;
	}


	public boolean isCompletado() {
		return completado;
	}

	public String getCodigo() {
		return codigo;
	}
	
	public void jugar(Integer minutos) {
		if(minutos>0 && !isCompletado()) {
			this.minutosJugados += minutos;
		}
	}
	public void completar() {
		this.completado = true;
	}
	
	public Double getHorasJugadas() {
		
		Double horasJugadas = (double)this.getMinutosJugados()/60;
		
		return horasJugadas;
	}

	@Override
	public String toString() {
		return "Videojuegos [codigo=" + codigo + ", titulo=" + titulo + ", minutosJugados=" + minutosJugados
				+ ", completado=" + completado + "]";
	}

	@Override
	public int hashCode() {
		return Objects.hash(codigo);
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		Videojuegos other = (Videojuegos) obj;
		return Objects.equals(codigo, other.codigo);
	}

	
	 
}
