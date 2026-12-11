package es.studium.Alumno;

public class Alumno {
	String nombre;
	String apellido;
	int edad;
	boolean pagado;
	Aula numAula;

	public Alumno(String nombre, String apellido, int edad, boolean pagado, Aula numAula) {
		super();
		this.nombre = nombre;
		this.apellido = apellido;
		this.edad = edad;
		this.pagado = pagado;
		this.numAula = numAula;
	}

	public String getNombre() {
		return nombre;
	}

	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

	public String getApellido() {
		return apellido;
	}

	public void setApellido(String apellido) {
		this.apellido = apellido;
	}

	public int getEdad() {
		return edad;
	}

	public void setEdad(int edad) {
		this.edad = edad;
	}

	public boolean isPagado() {
		return pagado;
	}

	public void setPagado(boolean pagado) {
		this.pagado = pagado;
	}

	public Aula getNumAula() {
		return numAula;
	}

	public void setNumAula(Aula numAula) {
		this.numAula = numAula;
	}

	public void mostrarDatosAlumnos() {
		System.out.println("Nombre del alumno: " + nombre);
		System.out.println("Apellidos: " + apellido);
		System.out.println("Edad del alumno: " + edad);
		System.out.println("¿Ha pagado?: " + pagado);
		System.out.println("Número del aula en la que estudia: " + numAula.getNombreAula());
	}
}