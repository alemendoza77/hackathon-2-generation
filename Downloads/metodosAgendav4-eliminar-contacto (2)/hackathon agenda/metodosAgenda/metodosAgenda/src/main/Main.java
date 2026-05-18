package main;

import modelo.Contacto;
import agenda.Agenda;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        // Creamos una agenda con capacidad para 5 contactos
        Agenda miAgenda = new Agenda(5);
        Scanner scanner = new Scanner(System.in);
        boolean salir = false;

        System.out.println("/========================================/");
        System.out.println("   BIENVENIDO Agenda GENERATION     ");
        System.out.println("          SISTEMA DE AGENDA            ");
        System.out.println("/========================================/");

        while (!salir) {
            System.out.println("\n--- MENÚ DE OPCIONES ---");
            System.out.println("1. Añadir contacto");
            System.out.println("2. Buscar contacto");
            System.out.println("3. Eliminar contacto");
            System.out.println("4. Listar todos los contactos");
            System.out.println("5. Ver estado de la agenda (Espacios)");
            System.out.println("6. Salir");
            System.out.print("Selecciona una opción: ");

            int opcion = scanner.nextInt();
            scanner.nextLine(); // Limpiar el buffer del scanner

            switch (opcion) {
                case 1:
                    System.out.println("\n[AÑADIR NUEVO CONTACTO]");
                    System.out.print("Introduce el Nombre: ");
                    String nombre = scanner.nextLine().trim();
                    System.out.print("Introduce el Apellido: ");
                    String apellido = scanner.nextLine().trim();
                    System.out.print("Introduce el Teléfono: ");
                    String telefono = scanner.nextLine().trim();

                    if (nombre.isEmpty() || apellido.isEmpty() || telefono.isEmpty()) {
                        System.out.println("Error: No puedes dejar campos vacíos.");
                    } else {
                        Contacto nuevoContacto = new Contacto(nombre, apellido, telefono);
                        miAgenda.añadirContacto(nuevoContacto);
                    }
                    break;

                case 2:
                    System.out.println("\n[BUSCAR CONTACTO]");
                    System.out.print("Introduce el Nombre a buscar: ");
                    String nomBuscar = scanner.nextLine().trim();
                    System.out.print("Introduce el Apellido a buscar: ");
                    String apeBuscar = scanner.nextLine().trim();

                    miAgenda.buscarContacto(nomBuscar, apeBuscar);
                    break;

                case 3:
                    System.out.println("\n[ELIMINAR CONTACTO]");
                    System.out.print("Introduce el Nombre del contacto a eliminar: ");
                    String nomEliminar = scanner.nextLine().trim();
                    System.out.print("Introduce el Apellido del contacto a eliminar: ");
                    String apeEliminar = scanner.nextLine().trim();

                    miAgenda.eliminarContacto(nomEliminar, apeEliminar);
                    break;

                case 4:
                    System.out.println("\n[CATÁLOGO DE CONTACTOS]");
                    miAgenda.listarContactos();
                    break;

                case 5:
                    System.out.println("\n[ESTADO DE LA AGENDA]");
                    miAgenda.agendaLlena();
                    miAgenda.espaciosLibres();
                    break;

                case 6:
                    salir = true;
                    System.out.println("\nCerrando el sistema de la agenda. Hasta luego mi amor");
                    break;

                default:
                    System.out.println("1" + "Opción inválida; Por favor, selecciona una opción del 1 al 6.");
                    break;
            }
        }

        scanner.close(); // Cerramos el recurso de manera segura
    }
}