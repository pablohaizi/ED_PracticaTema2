package es.studium.Pelicula;

public class TestPelicula {

	public static void main(String[] args) {
		Pelicula pelicula1 = new Pelicula("Los Tres Cerditos", 1995, 1.40);
		Pelicula pelicula2 = new Pelicula("Doraemon", 2006, 2.10);
		Pelicula pelicula3 = new Pelicula("Pokemon", 2000, 1.45);
		
		pelicula1.mostrarDatos();
		pelicula2.mostrarDatos();
		pelicula3.mostrarDatos();
	}
}