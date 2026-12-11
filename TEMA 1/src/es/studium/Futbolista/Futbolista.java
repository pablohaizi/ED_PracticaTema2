package es.studium.Futbolista;

public class Futbolista {
	String nombreFutbolista;
	String apellidoFutbolista;
	boolean comunitario;
	Equipo equipo;

	public Futbolista(String nombreFutbolista, String apellidoFutbolista, boolean comunitario, Equipo equipo) {
		super();
		this.nombreFutbolista = nombreFutbolista;
		this.apellidoFutbolista = apellidoFutbolista;
		this.comunitario = comunitario;
		this.equipo = equipo;
	}

	public String getNombreFutbolista() {
		return nombreFutbolista;
	}

	public void setNombreFutbolista(String nombreFutbolista) {
		this.nombreFutbolista = nombreFutbolista;
	}

	public String getApellidoFutbolista() {
		return apellidoFutbolista;
	}

	public void setApellidoFutbolista(String apellidoFutbolista) {
		this.apellidoFutbolista = apellidoFutbolista;
	}

	public boolean isComunitario() {
		return comunitario;
	}

	public void setComunitario(boolean comunitario) {
		this.comunitario = comunitario;
	}

	public Equipo getEquipo() {
		return equipo;
	}

	public void setEquipo(Equipo equipo) {
		this.equipo = equipo;
	}
	
	public void mostrarDatosFutbolista() {
		System.out.println("Nombre del futbolista: " + nombreFutbolista);
		System.out.println("Apellido del futbolista: " + apellidoFutbolista);
		System.out.println("¿Es comunitario?" + comunitario);
		System.out.println("Equipo: " + equipo.getNombreEquipo());
	}
}