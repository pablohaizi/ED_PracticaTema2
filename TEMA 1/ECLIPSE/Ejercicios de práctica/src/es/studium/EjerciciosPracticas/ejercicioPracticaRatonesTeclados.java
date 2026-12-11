package es.studium.EjerciciosPracticas;
public class ejercicioPracticaRatonesTeclados {
	
	public static void main(String[] args) {
		double raton = 19.99;
		double teclado = 39.5;
		
		System.out.println("El precio total de ratones es: " + calcularTotalRaton(raton));
		System.out.println("El precio total de teclados es: " + calcularTotalTeclado(teclado));
		System.out.println("El precio total es: " + calcularTotal(raton, teclado));
		
	}
		
		public static double calcularTotalRaton(double raton) {
			return (double) raton * 3;
		}
		
		public static double calcularTotalTeclado(double teclado) {
			return (double) teclado * 5;
		}
		
		public static double calcularTotal(double raton, double teclado) {
			return (double) raton * 3 + teclado * 5;
		}
}