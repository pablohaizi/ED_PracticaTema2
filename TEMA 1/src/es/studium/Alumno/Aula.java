package es.studium.Alumno;

public class Aula {
	String nombreAula;
	int aforoAula;

	public Aula(String nombreAula, int aforoAula) {
		super();
		this.nombreAula = nombreAula;
		this.aforoAula = aforoAula;
	}

	public String getNombreAula() {
		return nombreAula;
	}

	public void setNombreAula(String nombreAula) {
		this.nombreAula = nombreAula;
	}

	public int getAforoAula() {
		return aforoAula;
	}

	public void setAforoAula(int aforoAula) {
		this.aforoAula = aforoAula;
	}
	
	public void mostrarDatosAula() {
		System.out.println("Nombre del aula: " + nombreAula);
		System.out.println("Capacidad de alumnos: " + aforoAula);
	}
}