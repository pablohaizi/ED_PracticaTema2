package es.studium.Coche;

public class Coche {
	String fabricante;
	String modelo;
	int anoFabricacion;
	boolean gasolina;
	
	public Coche(String fabricante, String modelo, int anoFabricacion, boolean gasolina) {
		super();
		this.fabricante = fabricante;
		this.modelo = modelo;
		this.anoFabricacion = anoFabricacion;
		this.gasolina = gasolina;
	}

	public String getFabricante() {
		return fabricante;
	}

	public void setFabricante(String fabricante) {
		this.fabricante = fabricante;
	}

	public String getModelo() {
		return modelo;
	}

	public void setModelo(String modelo) {
		this.modelo = modelo;
	}

	public int getAnoFabricacion() {
		return anoFabricacion;
	}

	public void setAnoFabricacion(int anoFabricacion) {
		this.anoFabricacion = anoFabricacion;
	}

	public boolean isGasolina() {
		return gasolina;
	}

	public void setGasolina(boolean gasolina) {
		this.gasolina = gasolina;
	}
	
	public void mostrarDatosCoche() {
		System.out.println("Fabricante: " + fabricante);
		System.out.println("Modelo: " + modelo);
		System.out.println("Año de feabricación: " + anoFabricacion);
		System.out.println("¿Es de gasolina?: " + gasolina);
	}
}