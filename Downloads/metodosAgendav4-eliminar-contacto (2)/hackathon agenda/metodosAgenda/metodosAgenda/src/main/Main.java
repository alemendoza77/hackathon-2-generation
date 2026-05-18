package main;

import modelo.Contacto;
import agenda.Agenda;

public class Main {
    public static void main(String[] args) {
        // Creamos una agenda para probar el límite fácilmente
        Agenda miAgenda = new Agenda(5);

        // Corregido: Ahora pasamos Nombre, Apellido y Teléfono por separado para el nuevo constructor
        Contacto c1 = new Contacto("Israel", "Espinosa", "5566523658");
        Contacto c2 = new Contacto("Javier", "Bahena", "5512345678");
        Contacto c3 = new Contacto("Ale", "Mendoza", "5512345895");
        Contacto c4 = new Contacto("Diego", "Quiñonez", "5512345674");
        Contacto c5 = new Contacto("Carlos", "Enriqve", "5512345671");

        // Mismo nombre y apellido que c1 y c2, pero diferente teléfono para probar restricciones de duplicados
        Contacto c6 = new Contacto("israel", "espinosa", "5599999999");
        Contacto c7 = new Contacto("javier", "bahena", "5500000000");

        System.out.println("=== Pruebas de la Agenda ===");

        // Añadimos los primeros contactos normales
        miAgenda.añadirContacto(c1);
        miAgenda.añadirContacto(c2);
        miAgenda.añadirContacto(c3);
        miAgenda.añadirContacto(c4);
        miAgenda.añadirContacto(c5);

        System.out.println("\n=== Prueba de Duplicados e Inserción con Agenda Llena ===");
        // Intentamos meter un duplicado (Validación de Nombre y Apellido ignorando mayúsculas)
        miAgenda.añadirContacto(c6);

        // Intentamos meter otro contacto cuando el arreglo ya llegó a su límite
        miAgenda.añadirContacto(c7);

        System.out.println("\n=== Prueba de la Funcionalidad: Listar Contactos ===");
        // Mostramos el catálogo ordenado alfabéticamente
        miAgenda.listarContactos();

        System.out.println("\n=== Prueba de la Funcionalidad: Buscar Contacto ===");
        // Buscamos un contacto existente
        miAgenda.buscarContacto("Ale", "Mendoza");

        // Buscamos un contacto que no existe
        miAgenda.buscarContacto("Pedro", "Páramo");

        System.out.println("\n=== Prueba de la Funcionalidad: Eliminar Contacto ===");
        // Eliminar un contacto existente (debe liberar espacio)
        miAgenda.eliminarContacto("Ale", "Mendoza");

        // Verificar que se liberó espacio (ahora debería haber cupo)
        miAgenda.listarContactos();

        // Eliminar un contacto que no existe
        miAgenda.eliminarContacto("Pedro", "Páramo");

        // Ahora sí debería poder añadirse un contacto (antes la agenda estaba llena)
        Contacto c8 = new Contacto("Ana", "López", "5522223333");
        miAgenda.añadirContacto(c8);
        miAgenda.listarContactos();

        // llamamos al método, que ya imprime el mensaje
        System.out.println("\n=== Estado de la Agenda ===");
        miAgenda.agendaLlena();
        miAgenda.espaciosLibres();
    }
}