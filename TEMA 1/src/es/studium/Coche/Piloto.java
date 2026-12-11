package es.studium.Coche;

public class Piloto {
	String nombre;
	String nacionalidad;
	Coche coche;

	public Piloto(String nombre, String nacionalidad, Coche coche) {
		super();
		this.nombre = nombre;
		this.nacionalidad = nacionalidad;
		this.coche = coche;
	}

	public String getNombre() {
		return nombre;
	}

	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

	public String getNacionalidad() {
		return nacionalidad;
	}

	public void setNacionalidad(String nacionalidad) {
		this.nacionalidad = nacionalidad;
	}

	public Coche getCoche() {
		return coche;
	}

	public void setCoche(Coche coche) {
		this.coche = coche;
	}

	public void mostrarDatosPiloto() {
		System.out.println("Nombre: " + nombre);
		System.out.println("Nacionalidad: " + nacionalidad);
		System.out.println("Coche: " + coche.getModelo());
	}
}