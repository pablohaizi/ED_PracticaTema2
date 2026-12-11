package es.studium.Alumno;

public class TestEscuela {

	public static void main(String[] args) {
		Aula aula1 = new Aula("401", 30);
		Aula aula2 = new Aula("402", 26);
		
		Alumno alumno1 = new Alumno("Sofía", "Navarro Ruíz", 20, true, aula1);
		Alumno alumno2 = new Alumno("Mateo", "Delgado Castillo", 19, true, aula1);
		Alumno alumno3 = new Alumno("Elena", "Morales Serrano", 21, false, aula2);
		
		System.out.println(alumno1.getNombre() + " " + alumno1.getApellido() + " estudia en el aula " + alumno1.numAula.getNombreAula() + ".");
		System.out.println(alumno2.getNombre() + " " + alumno2.getApellido() + " estudia en el aula " + alumno2.numAula.getNombreAula() + ".");
		System.out.println(alumno3.getNombre() + " " + alumno3.getApellido() + " estudia en el aula " + alumno3.numAula.getNombreAula() + ".");
	}
}