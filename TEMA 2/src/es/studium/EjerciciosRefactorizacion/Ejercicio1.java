package es.studium.EjerciciosRefactorizacion;

public class Ejercicio1 {

	public static final double IVA = 0.21; 	// La declaramos fuera del main para que
											//podamos acceder a la variable en todo el codigo

	public static void main(String[] args) {
		double total1 = calcularPrecioFinal(100);
		double total2 = calcularPrecioFinal(250);
		double total3 = calcularPrecioFinal(80);

		System.out.println("Producto 1: " + total1);
		System.out.println("Producto 2: " + total2);
		System.out.println("Producto 3: " + total3);
	}

	public static double calcularPrecioFinal(double precio) {
		double iva = precio * IVA;
		return precio + iva;
	}
}