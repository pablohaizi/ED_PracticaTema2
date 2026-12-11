package Practica;

public class Asignatura {
	String nombreAsignatura;
	int numHorasAsignatura;
	int codigoAsignatura;

	public Asignatura(String nombreAsignatura, int numHorasAsignatura, int codigoAsignatura) {
		super();
		this.nombreAsignatura = nombreAsignatura;
		this.numHorasAsignatura = numHorasAsignatura;
		this.codigoAsignatura = codigoAsignatura;
	}

	public String getNombreAsignatura() {
		return nombreAsignatura;
	}

	public void setNombreAsignatura(String nombreAsignatura) {
		this.nombreAsignatura = nombreAsignatura;
	}

	public int getNumHorasAsignatura() {
		return numHorasAsignatura;
	}

	public void setNumHorasAsignatura(int numHorasAsignatura) {
		this.numHorasAsignatura = numHorasAsignatura;
	}

	public int getCodigoAsignatura() {
		return codigoAsignatura;
	}

	public void setCodigoAsignatura(int codigoAsignatura) {
		this.codigoAsignatura = codigoAsignatura;
	}

	public void mostrarDatosAsignaturas() {
		System.out.println("Nombre de la asignatura: " + nombreAsignatura);
		System.out.println("Número de horas de la asignatura: " + numHorasAsignatura);
		System.out.println("Código de la asignatura: " + codigoAsignatura);
	}
}