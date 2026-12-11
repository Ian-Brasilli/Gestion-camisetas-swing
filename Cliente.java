package camisetasdep;

import java.util.ArrayList;
import java.util.List;

/**
 * 
 * @author Ra
 * 
 * Esta es la clase necesaria para generar y usar las demas ya que no hay orden de compra sin un cliente
 * Atributos, constructo y lista para poder usar los clientes para crear las ordenes
 * Metosos simples: getters, setters y tostring.
 */
public class Cliente {
    private String dni;
    private String nombre;
    private String apellido;
    private String direccion;

    // Lista estática propia de la clase
    public static List<Cliente> lista = new ArrayList<>();

    public Cliente(String dni, String nombre, String apellido, String direccion) {
        this.dni = dni;
        this.nombre = nombre;
        this.apellido = apellido;
        this.direccion = direccion;
    }

    public String getDni() { return dni; }
    public void setDni(String dni) { this.dni = dni; }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public String getApellido() { return apellido; }
    public void setApellido(String apellido) { this.apellido = apellido; }

    public String getDireccion() { return direccion; }
    public void setDireccion(String direccion) { this.direccion = direccion; }



    @Override
    public String toString() {
        return nombre + " " + apellido;
    }
}