import java.time.LocalTime;
import java.util.Scanner;

/**
 * Clase encargada de gestionar el registro, almacenamiento y búsqueda
 * de los estudiantes dentro del sistema mediante un arreglo dinámico.
 * * @author Lenin Gualoto
 * @author Pablo Cevallos
 * @version 1.0
 */

public class Main {
        // Punto de entrada del programa, donde se muestra un menú para registrar
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        SistemaRegistro sistema =
                new SistemaRegistro();

        int opcion;

        do {

            System.out.println(
                    "\n===== ESPE =====");

            System.out.println(
                    "1. Registrar Entrada");

            System.out.println(
                    "2. Registrar Salida");

            System.out.println(
                    "3. Mostrar Usuarios");

            System.out.println(
                    "4. Salir");

            System.out.print(
                    "Opcion: ");

            opcion = sc.nextInt();

            sc.nextLine();

            switch(opcion) {
                case 1:

                    System.out.println("Numero de Cedula:");
                    String cedulaE = sc.nextLine();

                    Estudiante usuarioE =sistema.buscar(cedulaE);

                    // SI EXISTE

                    if(usuarioE != null) {

                        System.out.println( "\nUSUARIO ENCONTRADO");
                        usuarioE.mostrar();
                    }

                    // SI NO EXISTE

                    else {
                        System.out.println("USUARIO NUEVO");
                        System.out.print("Nombre: ");
                        String nombre = sc.nextLine();
                        System.out.print("Carrera: ");
                        String carrera = sc.nextLine();
                        usuarioE = new Estudiante(nombre,cedulaE,carrera);
                        sistema.agregar(usuarioE);
                        System.out.println("Usuario guardado");
                    }

                    System.out.println("Hora Entrada: " + LocalTime.now());

                    break;

                case 2:

                    System.out.println("Numero de Cedula:");
                    String cedulaS = sc.nextLine();
                    Estudiante usuarioS = sistema.buscar(cedulaS);
                    
                    if(usuarioS != null) {
                        System.out.println("USUARIO ENCONTRADO");
                        usuarioS.mostrar();
                        System.out.println("Hora Salida: " + LocalTime.now());
                    }

                    else {
                        System.out.println("Usuario no existe");
                    }

                    break;

                case 3:

                    System.out.println("=== USUARIOS ===");
                    sistema.mostrarUsuarios();

                    break;

                case 4:

                    System.out.println("Sistema cerrado");

                    break;

                default:

                    System.out.println( "Opcion incorrecta");
            }

        } while(opcion != 4);
        sc.close();        
    }
}