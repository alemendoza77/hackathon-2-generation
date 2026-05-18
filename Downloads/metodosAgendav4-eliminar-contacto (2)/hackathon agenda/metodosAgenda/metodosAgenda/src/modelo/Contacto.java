package modelo;

import java.util.Objects;

public class Contacto {
    private String nombre;
    private String apellido; // Añadimos el apellido
    private String telefono;

    public Contacto(String nombre, String apellido, String telefono) {
        this.nombre = nombre;
        this.apellido = apellido;
        this.telefono = telefono;
    }

    public String getNombre() {
        return nombre;
    }

    public String getApellido() { // Getter para el apellido
        return apellido;
    }

    public String getTelefono() {
        return telefono;
    }

    // Criterio del hackatón: Mismo nombre y apellido (sin distinguir entre mayúsculas y minúsculas)
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Contacto otro = (Contacto) obj;
        return this.nombre.equalsIgnoreCase(otro.nombre) &&
                this.apellido.equalsIgnoreCase(otro.apellido);
    }

    @Override
    public int hashCode() {
        return Objects.hash(nombre.toLowerCase(), apellido.toLowerCase());
    }
}