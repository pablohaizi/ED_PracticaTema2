package es.studium.PracticaTema2;

/**
 * Clase que representa una cuenta bancaria asociada a un cliente.
 * Permite consultar el saldo y realizar ingresos, retiradas y transferencias.
 * 
 * @author Pablo
 * @version 1.0
 */
public class Cuenta {
	private static final double SALDO_INICIAL = 100.0;

	private int numeroCuenta;
	private double saldo;
	private Cliente cliente;

	/**
	 * Constructor por defecto que crea una cuenta con número 0, saldo inicial por defecto y cliente vacío.
	 */
	public Cuenta() {
		this.numeroCuenta = 0;
		this.saldo = SALDO_INICIAL;
		this.cliente = new Cliente();
	}

	/**
	 * Constructor con parámetros que asigna un número de cuenta y un titular,
	 * estableciendo el saldo inicial por defecto en 100 euros.
	 * 
	 * @param numeroCuenta Número identificador de la cuenta bancaria.
	 * @param cliente      Objeto Cliente titular de la cuenta.
	 */
	public Cuenta(int numeroCuenta, Cliente cliente) {
		this.numeroCuenta = numeroCuenta;
		this.saldo = SALDO_INICIAL;
		this.cliente = cliente;
	}

	/**
	 * Obtiene el número de cuenta bancaria.
	 * 
	 * @return Número entero identificador de la cuenta.
	 */
	public int getNumeroCuenta() {
		return numeroCuenta;
	}

	/**
	 * Modifica el número de cuenta bancaria.
	 * 
	 * @param numeroCuenta Nuevo número de cuenta.
	 */
	public void setNumeroCuenta(int numeroCuenta) {
		this.numeroCuenta = numeroCuenta;
	}

	/**
	 * Obtiene el saldo disponible en la cuenta.
	 * 
	 * @return Saldo actual en euros.
	 */
	public double getSaldo() {
		return saldo;
	}

	/**
	 * Establece directamente el saldo de la cuenta.
	 * 
	 * @param saldo Nuevo saldo en euros.
	 */
	public void setSaldo(double saldo) {
		this.saldo = saldo;
	}

	/**
	 * Obtiene el cliente titular de la cuenta.
	 * 
	 * @return Objeto Cliente asociado a la cuenta.
	 */
	public Cliente getCliente() {
		return cliente;
	}

	/**
	 * Asigna un nuevo cliente titular a la cuenta.
	 * 
	 * @param cliente Nuevo objeto Cliente titular.
	 */
	public void setCliente(Cliente cliente) {
		this.cliente = cliente;
	}

	/**
	 * Incrementa el saldo de la cuenta con la cantidad indicada si es positiva.
	 * 
	 * @param cantidad Importe en euros a ingresar.
	 */
	public void ingresar(double cantidad) {
		if (cantidad > 0) {
			this.saldo += cantidad;
		}
	}

	/**
	 * Descuenta la cantidad indicada del saldo si es positiva y hay fondos suficientes.
	 * 
	 * @param cantidad Importe en euros a retirar.
	 * @return {@code true} si la retirada se realizó con éxito; {@code false} si no hay saldo suficiente.
	 */
	public boolean retirar(double cantidad) {
		if (cantidad > 0 && this.saldo >= cantidad) {
			this.saldo -= cantidad;
			return true;
		}
		return false;
	}

	/**
	 * Transfiere una cantidad de dinero desde esta cuenta hacia una cuenta destino.
	 * 
	 * @param cuentaDestino Cuenta bancaria que recibirá el dinero.
	 * @param cantidad      Importe en euros a transferir.
	 */
	public void transferir(Cuenta cuentaDestino, double cantidad) {
		if (this.retirar(cantidad)) {
			cuentaDestino.ingresar(cantidad);
		}
	}
}