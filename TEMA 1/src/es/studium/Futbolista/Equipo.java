package es.studium.Futbolista;

public class Equipo {
	String nombreEquipo;
	int anoFundacion;
	int numSocios;

	public Equipo(String nombreEquipo, int anoFundacion, int numSocios) {
		super();
		this.nombreEquipo = nombreEquipo;
		this.anoFundacion = anoFundacion;
		this.numSocios = numSocios;
	}

	public String getNombreEquipo() {
		return nombreEquipo;
	}

	public void setNombreEquipo(String nombreEquipo) {
		this.nombreEquipo = nombreEquipo;
	}

	public int getAnoFundacion() {
		return anoFundacion;
	}

	public void setAnoFundacion(int anoFundacion) {
		this.anoFundacion = anoFundacion;
	}

	public int getNumSocios() {
		return numSocios;
	}

	public void setNumSocios(int numSocios) {
		this.numSocios = numSocios;
	}

	public void mostrarDatosEquipo() {
		System.out.println("Nombre del equipo: " + nombreEquipo);
		System.out.println("Año de fundación: " + anoFundacion);
		System.out.println("Número de socios: " + numSocios);
	}
}