package es.studium.PracticaTema2;

public class Cliente {
	private String dniCliente;
	private String nombreCliente;
	private String direccionCliente;

	public Cliente() {
		this.dniCliente = "";
		this.nombreCliente = "";
		this.direccionCliente = "";
	}

	public Cliente(String dniCliente, String nombreCliente, String direccionCliente) {
		this.dniCliente = dniCliente;
		this.nombreCliente = nombreCliente;
		this.direccionCliente = direccionCliente;
	}

	public String getDni() {
		return dniCliente;
	}

	public void setDni(String dniCliente) {
		this.dniCliente = dniCliente;
	}

	public String getNombre() {
		return nombreCliente;
	}

	public void setNombre(String nombreCliente) {
		this.nombreCliente = nombreCliente;
	}

	public String getDireccion() {
		return direccionCliente;
	}

	public void setDireccion(String direccionCliente) {
		this.direccionCliente = direccionCliente;
	}
}