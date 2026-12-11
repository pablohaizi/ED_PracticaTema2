package es.studium.Libro;

public class TestBiblioteca {

	public static void main(String[] args) {
		Autor autor1 = new Autor("Gabriel", "García Márquez", "Colombiano");
		Autor autor2 = new Autor("Carlos", "Ruíz Zafón", "Española");
		Autor autor3 = new Autor("George", "Orwell", "Británica");
		
		Libro libro1 = new Libro("Cien años de soledad", autor1, 1976, "Editorial Sudamericana", 471);
		Libro libro2 = new Libro("La sombra del viento", autor2, 2001, "Editorial Planeta", 569);
		Libro libro3 = new Libro("1984", autor3, 1949, "Secker & Warburg", 380);
		
		System.out.println(libro1.getTitulo() + " tiene " + libro1.getNumPag() + " páginas y el nombre y apellidos del autor es " + autor1.getNombreAutor() + " " + autor1.apellidosAutor + ".");
		System.out.println(libro2.getTitulo() + " tiene " + libro2.getNumPag() + " páginas y el nombre y apellidos del autor es " + autor2.getNombreAutor() + " " + autor2.apellidosAutor + ".");
		System.out.println(libro3.getTitulo() + " tiene " + libro3.getNumPag() + " páginas y el nombre y apellidos del autor es " + autor3.getNombreAutor() + " " + autor3.apellidosAutor + ".");
	}
}