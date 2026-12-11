package es.studium.Coche;

public class TestCarrera {

	public static void main(String[] args) {
		Coche coche1 = new Coche("Toyota", "Yaris", 2005, true);
		Coche coche2 = new Coche("Ford", "Fiesta", 1995, false);
		
		Piloto piloto1 = new Piloto("Fernando", "Español", coche1);
		Piloto piloto2 = new Piloto("Mark", "Inglés", coche2);
		
		System.out.println("Hola, me llamo " + piloto1.getNombre());
		System.out.println("Hola, me llamo " + piloto2.getNombre());
	}
}