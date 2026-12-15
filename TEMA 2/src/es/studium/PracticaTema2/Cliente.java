package es.studium.PracticaTema2;

public class Cliente {
	String dniCliente;
	String nombreCliente;
	String direccionCliente;

	public Cliente(String dniCliente, String nombreCliente, String direccionCliente) {
		super();
		this.dniCliente = dniCliente;
		this.nombreCliente = nombreCliente;
		this.direccionCliente = direccionCliente;
	}

	public String getDniCliente() {
		return dniCliente;
	}

	public void setDniCliente(String dniCliente) {
		this.dniCliente = dniCliente;
	}

	public String getNombreCliente() {
		return nombreCliente;
	}

	public void setNombreCliente(String nombreCliente) {
		this.nombreCliente = nombreCliente;
	}

	public String getDireccionCliente() {
		return direccionCliente;
	}

	public void setDireccionCliente(String direccionCliente) {
		this.direccionCliente = direccionCliente;
	}

	public void mostrarDatosCliente() {
		System.out.println("DNI del cliente: " + dniCliente);
		System.out.println("Nombre del cliente: " + nombreCliente);
		System.out.println("Dirección del cliente: " + direccionCliente);
	}
}