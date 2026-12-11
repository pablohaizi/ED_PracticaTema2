package es.studium.EjerciciosPracticas;

public class EjerciciosDePracticas6 {

	public static void main(String[] args) {
		double altura = 58;
		double base = 9;
	
		System.out.println("El área del rectángulo es: " + calcularArea(base, altura));
		System.out.println("El perímetro del rectángulo es: " + calcularPerimetro(base, altura));
	}
		
		public static double calcularArea(double altura, double base) {
			return (double) altura * base;
		}
		
		public static double calcularPerimetro(double altura, double base) {
			return (double) altura * base;
		}
}