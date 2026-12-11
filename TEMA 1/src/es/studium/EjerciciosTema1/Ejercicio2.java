package es.studium.EjerciciosTema1;

public class Ejercicio2 {

	public static void main(String[] args) {
		Ejercicio1 persona1 = new Ejercicio1();
		Ejercicio1 persona2 = new Ejercicio1("Jorge", "Sánchez García", "34231232", "Avda, la Paz, nº3", "954654382");

		persona1.MostrarDatos();
		persona2.MostrarDatos();
		persona2.setDni("34231232L");
		System.out.println(persona2.getDni());

	}
}