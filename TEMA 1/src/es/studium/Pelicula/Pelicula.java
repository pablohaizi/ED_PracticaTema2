package es.studium.Pelicula;

public class Pelicula {
	String titulo;
	int ano;
	double duracion;
	
	public Pelicula(String titulo, int ano, double duracion) {
		super();
		this.titulo = titulo;
		this.ano = ano;
		this.duracion = duracion;
	}

	public String getTitulo() {
		return titulo;
	}

	public void setTitulo(String titulo) {
		this.titulo = titulo;
	}

	public int getAno() {
		return ano;
	}

	public void setAno(int ano) {
		this.ano = ano;
	}

	public double getDuracion() {
		return duracion;
	}

	public void setDuracion(double duracion) {
		this.duracion = duracion;
	}
	
	public void mostrarDatos() {
		System.out.println("Título: " + titulo);
		System.out.println("Año: " + ano);
		System.out.println("Duración: " + duracion);
	}
}