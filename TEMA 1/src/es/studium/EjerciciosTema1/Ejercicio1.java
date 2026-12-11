package es.studium.EjerciciosTema1;

public class Ejercicio1 {
	String nombre;
	String apellidos;
	String dni;
	String domicilio;
	String telefono;

	public Ejercicio1(String nombre, String apellidos, String dni, String domicilio, String telefono) {
		super();
		this.nombre = nombre;
		this.apellidos = apellidos;
		this.dni = dni;
		this.domicilio = domicilio;
		this.telefono = telefono;
	}

	public Ejercicio1() {
		super();
		this.nombre = "";
		this.apellidos = "";
		this.dni = "";
		this.domicilio = "";
		this.telefono = "";
	}

	public String getNombre() {
		return nombre;
	}

	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

	public String getApellidos() {
		return apellidos;
	}

	public void setApellidos(String apellidos) {
		this.apellidos = apellidos;
	}

	public String getDni() {
		return dni;
	}

	public void setDni(String dni) {
		this.dni = dni;
	}

	public String getDomicilio() {
		return domicilio;
	}

	public void setDomicilio(String domicilio) {
		this.domicilio = domicilio;
	}

	public String getTelefono() {
		return telefono;
	}

	public void setTelefono(String telefono) {
		this.telefono = telefono;
	}

	public void MostrarDatos() {
		System.out.println("Nombre: " + nombre);
		System.out.println("Apellidos: " + apellidos);
		System.out.println("DNI: " + dni);
		System.out.println("Domicilio: " + domicilio);
		System.out.println("Teléfono: " + telefono);
	}

}