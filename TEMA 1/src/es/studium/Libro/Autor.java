package es.studium.Libro;

public class Autor {
	String nombreAutor;
	String apellidosAutor;
	String nacionalidadAutor;

	public Autor(String nombreAutor, String apellidosAutor, String nacionalidadAutor) {
		super();
		this.nombreAutor = nombreAutor;
		this.apellidosAutor = apellidosAutor;
		this.nacionalidadAutor = nacionalidadAutor;
	}

	public String getNombreAutor() {
		return nombreAutor;
	}

	public void setNombreAutor(String nombreAutor) {
		this.nombreAutor = nombreAutor;
	}

	public String getApellidosAutor() {
		return apellidosAutor;
	}

	public void setApellidosAutor(String apellidosAutor) {
		this.apellidosAutor = apellidosAutor;
	}

	public String getNacionalidadAutor() {
		return nacionalidadAutor;
	}

	public void setNacionalidadAutor(String nacionalidadAutor) {
		this.nacionalidadAutor = nacionalidadAutor;
	}

	public void mostrarDatosAutor() {
		System.out.println("Nombre: " + nombreAutor);
		System.out.println("Apellidos: " + apellidosAutor);
		System.out.println("Nacionalidad: " + nacionalidadAutor);
	}
}