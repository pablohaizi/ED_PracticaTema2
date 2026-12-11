package PracticaTema1;

public class Centro {
	String nombreCentro;
	String direccionCentro;
	int codigoCentro;

	public Centro(String nombreCentro, String direccionCentro, int codigoCentro) {
		super();
		this.nombreCentro = nombreCentro;
		this.direccionCentro = direccionCentro;
		this.codigoCentro = codigoCentro;
	}

	public String getNombreCentro() {
		return nombreCentro;
	}

	public void setNombreCentro(String nombreCentro) {
		this.nombreCentro = nombreCentro;
	}

	public String getDireccionCentro() {
		return direccionCentro;
	}

	public void setDireccionCentro(String direccionCentro) {
		this.direccionCentro = direccionCentro;
	}

	public int getCodigoCentro() {
		return codigoCentro;
	}

	public void setCodigoCentro(int codigoCentro) {
		this.codigoCentro = codigoCentro;
	}

	public void mostrarDatosCentro() {
		System.out.println("Nobre del centro: " + nombreCentro);
		System.out.println("Dirección del centro: " + direccionCentro);
		System.out.println("Código del centro: " + codigoCentro);
	}
}