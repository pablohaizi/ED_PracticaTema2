package es.studium.Futbolista;

public class TestLiga {

	public static void main(String[] args) {
		Equipo equipo1 = new Equipo("Real Betis Balompié", 1907, 85000);
		Equipo equipo2 = new Equipo("Sevilla Fútbol Club", 1890, 56000);
		
		Futbolista futbolista1 = new Futbolista("Pablo", "Fornals", false, equipo1);
		Futbolista futbolista2 = new Futbolista("Marc", "Bartra", false, equipo1);
		Futbolista futbolista3 = new Futbolista("Kike", "Salas", false, equipo2);
		Futbolista futbolista4 = new Futbolista("Rubén", "Vargas", true, equipo2);
		
		System.out.println(futbolista1.getNombreFutbolista() + " " + futbolista1.getApellidoFutbolista() + " juega en el " + futbolista1.equipo.getNombreEquipo() + ".");
		System.out.println(futbolista2.getNombreFutbolista() + " " + futbolista2.getApellidoFutbolista() + " juega en el " + futbolista2.equipo.getNombreEquipo() + ".");
		System.out.println(futbolista3.getNombreFutbolista() + " " + futbolista3.getApellidoFutbolista() + " juega en el " + futbolista3.equipo.getNombreEquipo() + ".");
		System.out.println(futbolista4.getNombreFutbolista() + " " + futbolista4.getApellidoFutbolista() + " juega en el " + futbolista4.equipo.getNombreEquipo() + ".");	
	}
}