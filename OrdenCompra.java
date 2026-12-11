package camisetasdep;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;


/**
 * Clase orden de compra
 * 2 array list, 1 para tipo de camiseta y otro para la antidad de la misma dentro de la orden
 * constructo con contador, fecha y marcado de "pendiente" automatico, solo hace falta el cliente para construir una orden
 * metodos comunes getters y setrers para los atributos y listas y metodo de calculo en base a precio y cantidad del producto en la lista
*/
public class OrdenCompra {
    private int numero;
    private Date fecha;
    private Cliente cliente;
    private String estado;
    private List<Camiseta> camisetas = new ArrayList<>();
    private List<Integer> cantidades = new ArrayList<>();

    public static List<OrdenCompra> lista = new ArrayList<>();
    public static int contador = 1; // contador de números de orden

    public OrdenCompra(Cliente cliente) {
        this.numero = contador++;
        this.cliente = cliente;
        this.fecha = new Date();
        this.estado = "pendiente";
    }

    public void agregarCamiseta(Camiseta c, int cantidad) {
        camisetas.add(c);
        cantidades.add(cantidad);
    }

    public double calcularTotal() {
        double total = 0;
        for (int i = 0; i < camisetas.size(); i++) {
            total += camisetas.get(i).calcularPrecioFinal() * cantidades.get(i);
        }
        return total;
    }

    public int getNumero() { return numero; }
    public void setNumero(int numero) { this.numero = numero; }

    public Date getFecha() { return fecha; }
    public void setFecha(Date fecha) { this.fecha = fecha; }

    public Cliente getCliente() { return cliente; }
    public void setCliente(Cliente cliente) { this.cliente = cliente; }

    public String getEstado() { return estado; }
    public void setEstado(String estado) { this.estado = estado; }

    public List<Camiseta> getCamisetas() { return camisetas; }
    public void setCamisetas(List<Camiseta> camisetas) { this.camisetas = camisetas; }

    public List<Integer> getCantidades() { return cantidades; }
    public void setCantidades(List<Integer> cantidades) { this.cantidades = cantidades; }
}