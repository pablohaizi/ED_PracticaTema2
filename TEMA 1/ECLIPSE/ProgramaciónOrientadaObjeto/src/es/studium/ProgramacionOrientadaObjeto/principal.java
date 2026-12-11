package es.studium.ProgramacionOrientadaObjeto;

public class principal
{

	public static void main(String[] args) {
		empleado empleado1 = new empleado ("Pablo", 1250.3 ,33);
		
		
		empleado1.mostrarDatos();

		empleado1.setEdad(45);
		empleado1.mostrarDatos();
	}
}