package PracticaTema1;

public class Asignatura {
	String nombreAsignatura;
	int numHoras;
	int codigoAsignatura;

	public Asignatura(String nombreAsignatura, int numHoras, int codigoAsignatura) {
		super();
		this.nombreAsignatura = nombreAsignatura;
		this.numHoras = numHoras;
		this.codigoAsignatura = codigoAsignatura;
	}

	public String getNombreAsignatura() {
		return nombreAsignatura;
	}

	public void setNombreAsignatura(String nombreAsignatura) {
		this.nombreAsignatura = nombreAsignatura;
	}

	public int getNumHoras() {
		return numHoras;
	}

	public void setNumHoras(int numHoras) {
		this.numHoras = numHoras;
	}

	public int getCodigoAsignatura() {
		return codigoAsignatura;
	}

	public void setCodigoAsignatura(int codigoAsignatura) {
		this.codigoAsignatura = codigoAsignatura;
	}
	
	public void mostrarDatosAsignatura() {
		System.out.println("Nombre de la asignatura: " + nombreAsignatura);
		System.out.println("Número de horas de la asignatura: " + numHoras);
		System.out.println("Código de la aasignatura: " + codigoAsignatura);
	}
}