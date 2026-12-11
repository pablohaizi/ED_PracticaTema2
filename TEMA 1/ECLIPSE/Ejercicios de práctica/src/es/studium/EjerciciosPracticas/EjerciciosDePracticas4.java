package es.studium.EjerciciosPracticas;

public class EjerciciosDePracticas4 {

	public static void main(String[] args) {
		int a = 5;
		int b = 8;
		
		int suma = a + b;
		int resta = a - b;
		int multiplicacion = a * b;
		double division = (double) a / b;
		
		System.out.println("La suma es: " + suma);
		System.out.println("La resta es: " + resta);
		System.out.println("La multiplicación es: " + multiplicacion);
		System.out.println("La división es: " + division);
	}
	
	public static int sumar (int a, int b) {
		return a + b;
	}

	public static int restar (int a, int b) {
		return a - b;
	}

	public static int multiplicar (int a, int b) {
		return a * b;
	}

	public static double dividir (int a, int b) {
		return (double) a / b;
	}
}