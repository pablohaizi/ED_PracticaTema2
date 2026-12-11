package Practica;

public class TestAcademiaDeIdiomas {

	public static void main(String[] args) {
		Asignatura asignatura1 = new Asignatura("Inglés B1", 6, 101);
		Asignatura asignatura2 = new Asignatura("Inglés B2", 4, 102);
		Asignatura asignatura3 = new Asignatura("Francés A2", 7, 103);
		Asignatura asignatura4 = new Asignatura("Francés B1", 5, 104);

		Centro centro1 = new Centro("Escuela de Inglés", "Reyes Católicos, 14", 201);
		Centro centro2 = new Centro("Escuela de Francés", "Cristóbal Colón, 92", 202);

		Alumno alumno1 = new Alumno("Ana Abel", "Paseo de América, 15", 1, 7, centro1, asignatura1);
		Alumno alumno2 = new Alumno("Benito Bueno", "Reyes Católicos, 16", 2, 6, centro1, asignatura2);
		Alumno alumno3 = new Alumno("Carmen Cano", "Reyes Católicos, 2", 3, 5, centro1, asignatura1);
		Alumno alumno4 = new Alumno("Esteban Escalera", "Isabel la Católica, 28", 4, 9, centro2, asignatura4);
		Alumno alumno5 = new Alumno("Francisco Farfán", "Cristóbal Colón, s/n", 5, 8.5, centro2, asignatura3);
		Alumno alumno6 = new Alumno("Pablo Franco", "Sol, 20", 6, 10, centro1, asignatura2);

		// 1. Mostrar por pantalla las direcciones de todos los centros.
		System.out.println("1. Mostrar por pantalla las direcciones de todos los centros.");
		System.out.println("Dirección del centro 1: " + centro1.getDireccionCentro() + ".");
		System.out.println("Dirección del centro 2: " + centro2.getDireccionCentro() + ".");

		System.out.println("----------------------------------------------------------------------------------");

		// 2. Mostrar por pantalla la dirección del centro en el que está matriculada Carmen.
		System.out.println("2. Mostrar por pantalla la dirección del centro en el que está matriculada Carmen.");
		System.out.println("La alumna: " + alumno3.getNombreAlumno() + ", está matriculada en el Centro: " + alumno3.getCentro().getNombreCentro() + ".");
		
		System.out.println("----------------------------------------------------------------------------------");

		// 3. Mostrar por pantalla la nota que Benito ha sacado en el B2.
		System.out.println("3. Mostrar por pantalla la nota que Benito ha sacado en el B2.");
		System.out.println("La nota que ha sacado " + alumno2.getNombreAlumno() + " en " + alumno2.getAsignatura().getNombreAsignatura() + " es un " + alumno2.getNotaAsignaturaAlumno() + ".");
	}
}