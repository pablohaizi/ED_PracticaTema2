package es.studium.EjerciciosRefactorizacion;

public class Ejercicio2 {

    private static final double PORCENTAJE_SS = 0.06;
    private static final double PORCENTAJE_IRPF = 0.15;

    public static void main(String[] args) {
        calcularNomina();
    }

    public static void calcularNomina() {
        String nombre = "Carlos";
        double salarioBase = 1500;
        double complemento = 200;
        double salarioBruto = calcularSalarioBruto(salarioBase, complemento);

        // DEDUCCIONES
        double seguridadSocial = calcularSeguridadSocial(salarioBruto);
        double irpf = calcularIrpf(salarioBruto);
        double totalDeducciones = calcularDeducciones(salarioBruto);
        double salarioNeto = salarioBruto - totalDeducciones;

        // 3. Mostramos resultados pasando los datos necesarios
        mostrarNomina(nombre, salarioBruto, seguridadSocial, irpf, salarioNeto);
    }

    // Ejercicio 2: Calcular salario bruto
    public static double calcularSalarioBruto(double salarioBase, double complemento) {
        return salarioBase + complemento;
    }

    // Ejercicio 3: Calcular deducciones
    public static double calcularDeducciones(double salarioBruto) {
        return calcularSeguridadSocial(salarioBruto) + calcularIrpf(salarioBruto);
    }

    private static double calcularSeguridadSocial(double salarioBruto) {
        return salarioBruto * PORCENTAJE_SS;
    }

    private static double calcularIrpf(double salarioBruto) {
        return salarioBruto * PORCENTAJE_IRPF;
    }

    // Ejercicio 4: Mostrar nómina
    private static void mostrarNomina(String nombre, double salarioBruto, double seguridadSocial, double irpf, double salarioNeto) {
        System.out.println("Trabajador: " + nombre);
        System.out.println("Salario bruto: " + salarioBruto);
        System.out.println("Seguridad Social: " + seguridadSocial);
        System.out.println("IRPF: " + irpf);
        System.out.println("Salario neto: " + salarioNeto);
    }
}