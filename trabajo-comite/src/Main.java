import java.util.ArrayList;
import java.util.Scanner;

public class Main {

    static ArrayList<Persona> personas = new ArrayList<>();
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {

        int opcion;

        do {
            System.out.println("\n --- MENU ---");
            System.out.println("1. Registrar Estudiante");
            System.out.println("2. Registrar Instructor");
            System.out.println("3. Buscar por ID");
            System.out.println("4. Mostrar todos");
            System.out.println("5. Salir");
        
            switch (opcion) {
                case 1:
                    registrarEstudiante();
                    break;
                case 2:
                    registrarInstructor();
                    break;
                case 3:
                    buscarPersona();
                    break;
                case 4:
                    mostrarTodos();
                    break;
                case 5:
                    System.out.println("Saliendo");
                    break;
                default:
                    System.out.println("Opcion invalida");
            }

        } while (opcion != 5);
    }

    public static void registrarEstudiante() {
        System.out.print("Nombre: ");
        String nombre = sc.nextLine();

        System.out.print("ID: ");
        String id = sc.nextLine();

        System.out.print("Correo: ");
        String correo = sc.nextLine();

        System.out.print("Curso: ");
        String curso = sc.nextLine();

        personas.add(new Estudiante(nombre, id, correo, curso));
        System.out.println("Estudiante registrado!");
    }

    public static void registrarInstructor() {
        System.out.print("Nombre: ");
        String nombre = sc.nextLine();

        System.out.print("ID: ");
        String id = sc.nextLine();

        System.out.print("Correo: ");
        String correo = sc.nextLine();

        System.out.print("Especialidad: ");
        String especialidad = sc.nextLine();

        personas.add(new Instructor(nombre, id, correo, especialidad));
        System.out.println("Instructor registrado!");
    }

    public static void buscarPersona() {
        System.out.print("Ingrese ID: ");
        String id = sc.nextLine();

        for (Persona p : personas) {
            if (p.getIdentificacion().equals(id)) {
                p.mostrarInformacion();
                return;
            }
        }

        System.out.println("Persona no encontrada");
    }

    public static void mostrarTodos() {
        if (personas.isEmpty()) {
            System.out.println("No hay registros");
            return;
        }

        for (Persona p : personas) {
            p.mostrarInformacion();
            System.out.println("------------------");
        }
    }
}