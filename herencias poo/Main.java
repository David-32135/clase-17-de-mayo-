import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Academia academia = new Academia();
        int opcion;

        do {
            System.out.println("\n===== ACADEMIA DE COMPUTACIÓN =====");
            System.out.println("1. Inscribir Alumno");
            System.out.println("2. Listar Alumnos");
            System.out.println("3. Buscar Alumno por Carnet");
            System.out.println("4. Salir");
            System.out.print("Seleccione una opción: ");

            opcion = sc.nextInt();
            sc.nextLine();

            switch (opcion) {
                case 1:
                    System.out.print("Nombre: ");
                    String nombre = sc.nextLine();

                    System.out.print("Edad: ");
                    int edad = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Carnet: ");
                    String carnet = sc.nextLine();

                    System.out.print("Promedio: ");
                    double promedio = sc.nextDouble();
                    sc.nextLine();

                    Alumno alumno = new Alumno(nombre, edad, carnet, promedio);

                    if (academia.inscribirAlumno(alumno)) {
                        System.out.println("\nAlumno registrado correctamente.");
                    } else {
                        System.out.println("\nError: El carnet ya existe.");
                    }
                    break;

                case 2:
                    academia.listarAlumnos();
                    break;

                case 3:
                    System.out.print("Ingrese el carnet: ");
                    String carnetBuscar = sc.nextLine();

                    Alumno encontrado = academia.buscarAlumno(carnetBuscar);

                    if (encontrado != null) {
                        System.out.println("\nAlumno encontrado:");
                        System.out.println(encontrado);
                    } else {
                        System.out.println("\nAlumno no encontrado.");
                    }
                    break;

                case 4:
                    System.out.println("\nSaliendo del sistema...");
                    break;

                default:
                    System.out.println("\nOpción inválida.");
            }
        } while (opcion != 4);

        sc.close();
    }
}
