package camisetasdep;

/**
 * 
 * @author Ra
 * 
 * Clase hija de la clase camiseta
 * Solo toma a la clase madre y le agrega un atributo
 * los metodos son para calcular su precio final en base a su tipo y el get del atributo añadido
 */

public class CamisetaFutbol extends Camiseta {
    private String tipoCompeticion;

    public CamisetaFutbol(String codigo, String marca, String equipo, String color,
                          double precio, String tipoCompeticion) {
        super(codigo, marca, equipo, color, precio);
        this.tipoCompeticion = tipoCompeticion;
    }

    @Override
    public double calcularPrecioFinal() {
        return getPrecio() * 1.10;
    }

    public String getTipoCompeticion() { return tipoCompeticion; }
    public void setTipoCompeticion(String tipoCompeticion) { this.tipoCompeticion = tipoCompeticion; }
}