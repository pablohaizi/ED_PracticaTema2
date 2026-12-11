package es.studium.ProgramacionOrientadaObjeto;

public class empleado {
	
	public empleado(String nombre, double sueldo, int edad){		// "Source" --> "Generate Constructor using Fields..."
		super();
		this.nombre = nombre;
		this.sueldo = sueldo;
		this.edad = edad;
	}
	
	public void mostrarDatos() {
		System.out.println("Nombre del empleado: " + nombre);
		System.out.println("Suledo del empleado: " + sueldo);
		System.out.println("Edad del empleado: " + edad);
	}
	
	public String getNombre() {
		return nombre;
	}

	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

	public double getSueldo() {
		return sueldo;
	}

	public void setSueldo(double sueldo) {
		this.sueldo = sueldo;
	}

	public int getEdad() {
		return edad;
	}

	public void setEdad(int edad) {
		this.edad = edad;
	}

	String nombre;
	double sueldo;
	int edad;
}