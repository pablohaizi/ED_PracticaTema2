package es.studium.Perros;

public class Ejercicio5 {
	String raza;
	double tamano;
	int edad;
	String color;
	
	public Ejercicio5(String raza, double tamano, int edad, String color) {
		super();
		this.raza = raza;
		this.tamano = tamano;
		this.edad = edad;
		this.color = color;
	}

	public String getRaza() {
		return raza;
	}

	public void setRaza(String raza) {
		this.raza = raza;
	}

	public double getTamano() {
		return tamano;
	}

	public void setTamano(double tamano) {
		this.tamano = tamano;
	}

	public int getEdad() {
		return edad;
	}

	public void setEdad(int edad) {
		this.edad = edad;
	}

	public String getColor() {
		return color;
	}

	public void setColor(String color) {
		this.color = color;
	}

	public void mostrarDatos() {
		System.out.println("Raza: " + raza);
		System.out.println("Tamaño: " + tamano);
		System.out.println("Edad: " + edad);
		System.out.println("Color: " + color);
	}
}