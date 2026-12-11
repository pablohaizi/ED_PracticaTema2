package es.studium.Perros;

public class TresPerros {

	public static void main(String[] args) {
		Ejercicio5 perro1 = new Ejercicio5("Bulldog", 1.20, 1, "Marrón");
		Ejercicio5 perro2 = new Ejercicio5("Caniche", 0.60, 2, "Blanco");
		Ejercicio5 perro3 = new Ejercicio5("San Bernardo", 1.30, 3, "Negro");

		System.out.println("La raza del perro es: " + perro2.getRaza() + " y el tamaño es: " + perro2.getTamano());
	}
}