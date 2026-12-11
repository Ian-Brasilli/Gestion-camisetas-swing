package camisetasdep;

/**
 * 
 * @author Ra
 * 
 * Clase hija de la clase camiseta
 * Solo toma a la clase madre y le agrega un atributo
 * los metodos son para calcular su precio final en base a su tipo y el get del atributo añadido
 */

public class CamisetaBasquetbol extends Camiseta {
    private String liga;

    public CamisetaBasquetbol(String codigo, String marca, String equipo, String color,
                              double precio, String liga) {
        super(codigo, marca, equipo, color, precio);
        this.liga = liga;
    }

    @Override
    public double calcularPrecioFinal() {
        return getPrecio() * 0.95;
    }

    public String getLiga() { return liga; }
    public void setLiga(String liga) { this.liga = liga; }
}