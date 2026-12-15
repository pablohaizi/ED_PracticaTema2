package es.studium.PracticaTema2;

public class Cuenta {
	private static final double SALDO_INICIAL = 100.0;
	
	private int numeroCuenta;
	private double saldo;
	private Cliente cliente;

	public Cuenta() {
		this.numeroCuenta = 0;
		this.saldo = SALDO_INICIAL;
		this.cliente = new Cliente();
	}

	public Cuenta(int numeroCuenta, Cliente cliente) {
		this.numeroCuenta = numeroCuenta;
		this.saldo = SALDO_INICIAL;
		this.cliente = cliente;
	}

	public int getNumeroCuenta() {
		return numeroCuenta;
	}

	public void setNumeroCuenta(int numeroCuenta) {
		this.numeroCuenta = numeroCuenta;
	}

	public double getSaldo() {
		return saldo;
	}

	public void setSaldo(double saldo) {
		this.saldo = saldo;
	}

	public Cliente getCliente() {
		return cliente;
	}

	public void setCliente(Cliente cliente) {
		this.cliente = cliente;
	}

	public void ingresar(double cantidad) {
		if (cantidad > 0) {
			this.saldo += cantidad;
		}
	}

	public boolean retirar(double cantidad) {
		if (cantidad > 0 && this.saldo >= cantidad) {
			this.saldo -= cantidad;
			return true;
		}
		return false;
	}

	public void transferir(Cuenta cuentaDestino, double cantidad) {
		if (this.retirar(cantidad)) {
			cuentaDestino.ingresar(cantidad);
		}
	}
}