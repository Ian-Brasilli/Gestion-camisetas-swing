package camisetasdep;

import java.util.ArrayList;
import java.util.List;

public abstract class Camiseta {
    private String codigo;
    private String marca;
    private String equipo;
    private String color;
    private double precio;

   /**
    * lista de la clase
    * constructo
    * Metodos basicos set, get y toString
    * Metodo abstractos para calcular el precio 
    */ 
    public static List<Camiseta> lista = new ArrayList<>();

    
    public Camiseta(String codigo, String marca, String equipo, String color, double precio) {
        this.codigo = codigo;
        this.marca = marca;
        this.equipo = equipo;
        this.color = color;
        this.precio = precio;
    }

    public abstract double calcularPrecioFinal();

    public String getCodigo() { return codigo; }
    public void setCodigo(String codigo) { this.codigo = codigo; }

    public String getMarca() { return marca; }
    public void setMarca(String marca) { this.marca = marca; }

    public String getEquipo() { return equipo; }
    public void setEquipo(String equipo) { this.equipo = equipo; }

    public String getColor() { return color; }
    public void setColor(String color) { this.color = color; }

    public double getPrecio() { return precio; }
    public void setPrecio(double precio) { this.precio = precio; }

    @Override
    public String toString() {
        return codigo + " - " + marca + " " + equipo;
    }
}