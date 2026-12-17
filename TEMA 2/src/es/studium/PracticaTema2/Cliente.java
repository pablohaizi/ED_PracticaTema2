package es.studium.PracticaTema2;

/**
 * Clase que representa a un cliente de la entidad bancaria.
 * Contiene sus datos personales básicos.
 * 
 * @author Pablo
 * @version 1.0
 */
public class Cliente {
	private String dniCliente;
	private String nombreCliente;
	private String direccionCliente;

	/**
	 * Constructor por defecto que inicializa los atributos del cliente vacíos.
	 */
	public Cliente() {
		this.dniCliente = "";
		this.nombreCliente = "";
		this.direccionCliente = "";
	}

	/**
	 * Constructor con parámetros para crear un cliente con sus datos completos.
	 * 
	 * @param dniCliente       Documento Nacional de Identidad del cliente.
	 * @param nombreCliente    Nombre y apellidos del cliente.
	 * @param direccionCliente Dirección postal del cliente.
	 */
	public Cliente(String dniCliente, String nombreCliente, String direccionCliente) {
		this.dniCliente = dniCliente;
		this.nombreCliente = nombreCliente;
		this.direccionCliente = direccionCliente;
	}

	/**
	 * Obtiene el DNI del cliente.
	 * 
	 * @return Cadena de texto con el DNI del cliente.
	 */
	public String getDni() {
		return dniCliente;
	}

	/**
	 * Establece o modifica el DNI del cliente.
	 * 
	 * @param dniCliente Nuevo DNI del cliente.
	 */
	public void setDni(String dniCliente) {
		this.dniCliente = dniCliente;
	}

	/**
	 * Obtiene el nombre completo del cliente.
	 * 
	 * @return Cadena de texto con el nombre del cliente.
	 */
	public String getNombre() {
		return nombreCliente;
	}

	/**
	 * Establece o modifica el nombre del cliente.
	 * 
	 * @param nombreCliente Nuevo nombre del cliente.
	 */
	public void setNombre(String nombreCliente) {
		this.nombreCliente = nombreCliente;
	}

	/**
	 * Obtiene la dirección postal del cliente.
	 * 
	 * @return Cadena de texto con la dirección del cliente.
	 */
	public String getDireccion() {
		return direccionCliente;
	}

	/**
	 * Establece o modifica la dirección postal del cliente.
	 * 
	 * @param direccionCliente Nueva dirección del cliente.
	 */
	public void setDireccion(String direccionCliente) {
		this.direccionCliente = direccionCliente;
	}
}