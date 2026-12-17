package es.studium.PracticaTema2;

/**
 * Clase principal de prueba que simula operaciones bancarias básicas
 * entre dos clientes (altas, consultas de saldo, ingresos, retiradas y transferencias).
 * 
 * @author Pablo
 * @version 1.0
 */
public class TestBanco {
	private static final String MONEDA = " euros.";

	/**
	 * Método principal que ejecuta la secuencia de pruebas de las operaciones bancarias.
	 * 
	 * @param args Argumentos de la línea de comandos (no utilizados).
	 */
	public static void main(String[] args) {
		/* Antonio y Beatriz se hacen clientes del banco */
		Cliente antonio = new Cliente("123456789Z", "Antonio Alonso", "Av. Pueblo Saharaui, s/n");
		Cliente beatriz = new Cliente("987654321A", "Beatriz Benítez", "Calle Sol, 4");

		/* Por defecto, todas las cuentas nuevas tienen 100€ */
		Cuenta cuentaAntonio = new Cuenta(48151, antonio);
		Cuenta cuentaBeatriz = new Cuenta(62342, beatriz);

		/* Antonio y Beatriz consultan el saldo */
		consultarSaldos(cuentaAntonio, cuentaBeatriz);

		/* Beatriz transfiere 50€ a Antonio */
		cuentaBeatriz.transferir(cuentaAntonio, 50);

		/* Antonio y Beatriz vuelven a consultar su saldo para comprobar que todo ha ido bien */
		consultarSaldos(cuentaAntonio, cuentaBeatriz);

		/* Antonio gana 100€ en una rifa y lo ingresa en su cuenta */
		cuentaAntonio.ingresar(100);

		/* Beatriz tiene que pagar 30€ a hacienda y retira el dinero */
		cuentaBeatriz.retirar(30);

		/* Antonio y Beatriz consultan de nuevo el saldo de su cuenta */
		consultarSaldos(cuentaAntonio, cuentaBeatriz);

		/* Antonio transfiere 50€ a Beatriz y vuelven a consultar el saldo de su cuenta */
		cuentaAntonio.transferir(cuentaBeatriz, 50);
		consultarSaldos(cuentaAntonio, cuentaBeatriz);
	}

	/**
	 * Muestra por consola el nombre del titular y el saldo actual de dos cuentas bancarias.
	 * 
	 * @param cuenta1 Primera cuenta a consultar.
	 * @param cuenta2 Segunda cuenta a consultar.
	 */
	private static void consultarSaldos(Cuenta cuenta1, Cuenta cuenta2) {
		System.out.println("La cuenta de " + cuenta1.getCliente().getNombre() + " tiene " + cuenta1.getSaldo() + MONEDA);
		System.out.println("La cuenta de " + cuenta2.getCliente().getNombre() + " tiene " + cuenta2.getSaldo() + MONEDA);
	}
}