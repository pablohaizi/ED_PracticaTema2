package es.studium.EjerciciosTema1;

public class Ejercicio4 {

	public static void main(String[] args) {
		Ejercicio3 empleado1 = new Ejercicio3();
		Ejercicio3 empleado2 = new Ejercicio3("Jorge", "Sánchez García", "34231232", "Avda, la Paz, nº3", "Programador", 954654382);

		empleado1.MostrarDatos();
		empleado2.MostrarDatos();
	}
}