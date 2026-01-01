import java.util.Scanner;
import java.util.ArrayList;

class Estudiante {
    String nombre;
    int edad;
    double promedio;

    Estudiante(String nombre, int edad, double promedio) {
        this.nombre = nombre;
        this.edad = edad;
        this.promedio = promedio;
    }

    void mostrar() {
        System.out.println("Nombre: " + nombre + " | Edad: " + edad + " | Promedio: " + promedio);
    }
}

public class Main {
    static ArrayList<Estudiante> lista = new ArrayList<>();
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        int opcion = 0;

        do {
            System.out.println("\n--- GESTOR DE ESTUDIANTES ---");
            System.out.println("1. Agregar estudiante");
            System.out.println("2. Listar estudiantes");
            System.out.println("3. Promedio general");
            System.out.println("4. Salir");
            System.out.print("Opción: ");
            opcion = sc.nextInt();
            sc.nextLine(); // limpiar buffer

            switch(opcion) {
                case 1: agregarEstudiante(); break;
                case 2: listarEstudiantes(); break;
                case 3: promedioGeneral(); break;
                case 4: System.out.println("Saliendo..."); break;
                default: System.out.println("Opción inválida"); break;
            }
        } while(opcion != 4);
    }

    static void agregarEstudiante() {
        System.out.print("Nombre: ");
        String nombre = sc.nextLine();
        System.out.print("Edad: ");
        int edad = sc.nextInt();
        System.out.print("Promedio: ");
        double promedio = sc.nextDouble();
        sc.nextLine(); // limpiar buffer
        lista.add(new Estudiante(nombre, edad, promedio));
        System.out.println("Estudiante agregado!");
    }

    static void listarEstudiantes() {
        if(lista.isEmpty()) {
            System.out.println("No hay estudiantes");
            return;
        }
        for(Estudiante e : lista) {
            e.mostrar();
        }
    }

    static void promedioGeneral() {
        if(lista.isEmpty()) {
            System.out.println("No hay estudiantes");
            return;
        }
        double suma = 0;
        for(Estudiante e : lista) {
            suma += e.promedio;
        }
        System.out.println("Promedio general: " + (suma / lista.size()));
    }
}
