package PracticaTema1;

public class Alumno {
	String nombreAlumno;
	String direccionAlumno;
	int numMatriculaAlumno;
	int notaAsignaturaAlumno;
	Centro centro;
	Asignatura asignatura;

	public Alumno(String nombreAlumno, String direccionAlumno, int numMatriculaAlumno, int notaAsignaturaAlumno,
			Centro centro, Asignatura asignatura) {
		super();
		this.nombreAlumno = nombreAlumno;
		this.direccionAlumno = direccionAlumno;
		this.numMatriculaAlumno = numMatriculaAlumno;
		this.notaAsignaturaAlumno = notaAsignaturaAlumno;
		this.centro = centro;
		this.asignatura = asignatura;
	}

	public String getNombreAlumno() {
		return nombreAlumno;
	}

	public void setNombreAlumno(String nombreAlumno) {
		this.nombreAlumno = nombreAlumno;
	}

	public String getDireccionAlumno() {
		return direccionAlumno;
	}

	public void setDireccionAlumno(String direccionAlumno) {
		this.direccionAlumno = direccionAlumno;
	}

	public int getNumMatriculaAlumno() {
		return numMatriculaAlumno;
	}

	public void setNumMatriculaAlumno(int numMatriculaAlumno) {
		this.numMatriculaAlumno = numMatriculaAlumno;
	}

	public int getNotaAsignaturaAlumno() {
		return notaAsignaturaAlumno;
	}

	public void setNotaAsignaturaAlumno(int notaAsignaturaAlumno) {
		this.notaAsignaturaAlumno = notaAsignaturaAlumno;
	}

	public Centro getCentro() {
		return centro;
	}

	public void setCentro(Centro centro) {
		this.centro = centro;
	}

	public Asignatura getAsignatura() {
		return asignatura;
	}

	public void setAsignatura(Asignatura asignatura) {
		this.asignatura = asignatura;
	}
	
	public void mostrarDatosAlumno() {
		System.out.println("Nombre del alumno: " + nombreAlumno);
		System.out.println("Direccion del alumno: " + direccionAlumno);
		System.out.println("Número de matricula: " + numMatriculaAlumno);
		System.out.println("Nota de cada asignatura: " + notaAsignaturaAlumno);
		System.out.println("Centro en el que estudia: " + centro.getNombreCentro());
		System.out.println("Asignaturas en la que está matriculado/a: " + asignatura.getNombreAsignatura());
	}
}