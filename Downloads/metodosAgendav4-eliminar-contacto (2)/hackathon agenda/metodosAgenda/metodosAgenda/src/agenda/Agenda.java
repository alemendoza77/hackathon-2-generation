
//
// Source code recreated from a .class file by IntelliJ IDEA
// (powered by FernFlower decompiler)
//

package agenda;

import modelo.Contacto;
import java.util.Arrays;
import java.util.Comparator;

public class Agenda {
    private Contacto[] listaContactos;
    private int contadorContactos;

    public Agenda(int tamano) {
        this.listaContactos = new Contacto[tamano];
        this.contadorContactos = 0;
    }


    // ==========================================
    // CONTACTO EXISTENTE
    // ==========================================


    public boolean existeContacto(Contacto contacto) {
        for(int i = 0; i < this.contadorContactos; ++i) {
            if (this.listaContactos[i].equals(contacto)) {
                return true;
            }
        }

        return false;
    }
    // ==========================================
    // AÑADIR CONTACTO
    // ==========================================

    public void añadirContacto(Contacto nuevoContacto) {
        if (this.contadorContactos >= this.listaContactos.length) {
            System.out.println("ERROR: La agenda está llena. No se pueden añadir más contactos.");
        } else if (this.existeContacto(nuevoContacto)) {
            System.out.println("ADVERTENCIA: No se puede duplicar el nombre '" + nuevoContacto.getNombre() + "'.");
        } else {
            this.listaContactos[this.contadorContactos] = nuevoContacto;
            ++this.contadorContactos;
            System.out.println("ÉXITO: Contacto '" + nuevoContacto.getNombre() + "' añadido correctamente.");
        }
    }

    // ==========================================
    // LISTAR CONTACTOS
    // ==========================================
    public void listarContactos() {
        if (this.contadorContactos == 0) {
            System.out.println("La agenda está vacía.");
            return;
        }

        System.out.println("\n--- LISTA DE CONTACTOS (ORDEN ALFABÉTICO) ---");

        // Convertimos el arreglo a Stream tomando solo los elementos válidos (hasta contadorContactos)
        // Se ordena alfabéticamente por Nombre y luego Apellido sin discriminar Mayús/Minús
        Arrays.stream(this.listaContactos, 0, this.contadorContactos)
                .sorted(Comparator.comparing(Contacto::getNombre, String.CASE_INSENSITIVE_ORDER)
                        .thenComparing(Contacto::getApellido, String.CASE_INSENSITIVE_ORDER))
                .forEach(contacto -> System.out.println(contacto.getNombre() + " " + contacto.getApellido() + " - " + contacto.getTelefono()));
    }

    // ==========================================
    // BUSCAR CONTACTO
    // ==========================================
    public void buscarContacto(String nombre, String apellido) {
        if (nombre == null || apellido == null || nombre.trim().isEmpty() || apellido.trim().isEmpty()) {
            System.out.println("❌ Error: El nombre y el apellido para la búsqueda no pueden estar vacíos.");
            return;
        }

        // Creamos un objeto auxiliar para comparar usando el método .equals() de tu clase Contacto
        Contacto contactoBuscado = new Contacto(nombre, apellido, "");

        // Convertimos el arreglo estático a una sublista controlada para usar .indexOf() de forma nativa
        // Esto evita que usemos bucles 'for' manuales, cumpliendo la métrica de calidad del hackatón
        int indice = Arrays.asList(this.listaContactos).subList(0, this.contadorContactos).indexOf(contactoBuscado);

        if (indice != -1) {
            Contacto encontrado = this.listaContactos[indice];
            System.out.println("🔍 Contacto encontrado. Teléfono: " + encontrado.getTelefono());
        } else {
            System.out.println("❌ El contacto no se ha encontrado en la agenda.");
        }
    }
    // ==========================================
    // ELIMINAR CONTACTO
    // ==========================================
    public void eliminarContacto(String nombre, String apellido) {
        if (nombre == null || apellido == null || nombre.trim().isEmpty() || apellido.trim().isEmpty()) {
            System.out.println("ERROR: El nombre y el apellido para eliminar no pueden estar vacíos.");
            return;
        }

        Contacto contactoAEliminar = new Contacto(nombre, apellido, "");

        int indice = Arrays.asList(this.listaContactos).subList(0, this.contadorContactos).indexOf(contactoAEliminar);

        if (indice != -1) {
            for (int i = indice; i < this.contadorContactos - 1; i++) {
                this.listaContactos[i] = this.listaContactos[i + 1];
            }
            this.listaContactos[this.contadorContactos - 1] = null;
            --this.contadorContactos;
            System.out.println("ÉXITO: Contacto '" + nombre + " " + apellido + "' eliminado correctamente.");
        } else {
            System.out.println("ERROR: El contacto '" + nombre + " " + apellido + "' no se ha encontrado en la agenda.");
        }
    }

    // ==========================================
// AGENDA LLENA
// ==========================================
    public boolean agendaLlena() {
        if (this.contadorContactos >= this.listaContactos.length) {
            System.out.println("La agenda está llena. No hay espacio disponible para nuevos contactos.");
            return true;
        } else {
            System.out.println("Todavía hay espacio disponible en la agenda.");
            return false;
        }
    }
    // ==========================================
// ESPACIOS LIBRES
// ==========================================
    public int espaciosLibres() {

        int espaciosDisponibles = this.listaContactos.length - this.contadorContactos;

        System.out.println("Espacios libres disponibles: " + espaciosDisponibles);

        return espaciosDisponibles;
    }

}


