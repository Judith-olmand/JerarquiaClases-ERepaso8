import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Escriba el nombre del empleado fijo:");
        String nombre = sc.nextLine();
        System.out.println("Escriba los años en la empresa:");
        int aniosHoras = sc.nextInt();
        sc.nextLine();

        EmpleadoFijo empleado = new EmpleadoFijo(nombre);
        System.out.println("El empleado " + empleado.getNombre() + " tiene un salario de " + empleado.calcularSalaio(aniosHoras));

        System.out.println("Escriba el nombre del empleado por horas: ");
        nombre = sc.nextLine();
        System.out.println("Escriba las horas trabajadas este mes: ");
        aniosHoras = sc.nextInt();
        sc.nextLine();
        EmpleadoPorHoras empleado2 = new EmpleadoPorHoras(nombre);
        System.out.println("El empleado " + empleado2.getNombre() + " tiene un salario de " + empleado2.calcularSalaio(aniosHoras));
    }
}