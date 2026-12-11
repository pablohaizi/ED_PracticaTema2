package es.studium.Libro;

public class Libro {
	String titulo;
	Autor autor;
	int anoPublicacion;
	String editorial;
	int numPag;

	public Libro(String titulo, Autor autor, int anoPublicacion, String editorial, int numPag) {
		super();
		this.titulo = titulo;
		this.autor = autor;
		this.anoPublicacion = anoPublicacion;
		this.editorial = editorial;
		this.numPag = numPag;
	}

	public String getTitulo() {
		return titulo;
	}

	public void setTitulo(String titulo) {
		this.titulo = titulo;
	}

	public Autor getAutor() {
		return autor;
	}

	public void setAutor(Autor autor) {
		this.autor = autor;
	}

	public int getAnoPublicacion() {
		return anoPublicacion;
	}

	public void setAnoPublicacion(int anoPublicacion) {
		this.anoPublicacion = anoPublicacion;
	}

	public String getEditorial() {
		return editorial;
	}

	public void setEditorial(String editorial) {
		this.editorial = editorial;
	}

	public int getNumPag() {
		return numPag;
	}

	public void setNumPag(int numPag) {
		this.numPag = numPag;
	}

	public void mostrarDatosLibro() {
		System.out.println("Título: " + titulo);
		System.out.println("Autor: " + autor.getNombreAutor());
		System.out.println("Año de publicación: " + anoPublicacion);
		System.out.println("Editorial: " + editorial);
		System.out.println("Número de páginas: " + numPag);
	}
}