package es.studium.EjerciciosTema1;

public class Ejercicio3 {
	String nombre;
	String apellidos;
	String dni;
	String domicilio;
	String puesto;
	int telefono;

	public Ejercicio3(String nombre, String apellidos, String dni, String domicilio, String puesto, int telefono) {
		super();
		this.nombre = nombre;
		this.apellidos = apellidos;
		this.dni = dni;
		this.domicilio = domicilio;
		this.puesto = puesto;
		this.telefono = telefono;
	}

	public Ejercicio3() {
		super();
		this.nombre = "";
		this.apellidos = "";
		this.dni = "";
		this.domicilio = "";
		this.puesto = "";
		this.telefono = 0;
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

	public String getPuesto() {
		return puesto;
	}

	public void setPuesto(String puesto) {
		this.puesto = puesto;
	}

	public int getTelefono() {
		return telefono;
	}

	public void setTelefono(int telefono) {
		this.telefono = telefono;
	}

	public void MostrarDatos() {
		System.out.println("Nombre: " + nombre);
		System.out.println("Apellidos: " + apellidos);
		System.out.println("DNI: " + dni);
		System.out.println("Domicilio: " + domicilio);
		System.out.println("Puesto: " + puesto);
		System.out.println("Teléfono: " + telefono);
	}
}