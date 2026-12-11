package camisetasdep;

import javax.swing.SwingUtilities;

public class Camisetasdep {
    public static void main(String[] args) {
        // ✅ desactiva DirectDraw para que Swing se dibuje bien fuera de NetBeans
        System.setProperty("sun.java2d.noddraw", "true");

        // ✅ precarga clientes, camisetas y órdenes de prueba
        cargarDatos();

        SwingUtilities.invokeLater(() -> {
            VentanaPrincipal ventana = new VentanaPrincipal();
            ventana.setLocationRelativeTo(null);
            ventana.setVisible(true);
        });
    }

    // ==================== DATOS PRECARGADOS ====================
    public static void cargarDatos() {

        // ----- 3 Clientes -----
        Cliente c1 = new Cliente("11111111", "Juan", "Perez", "Av. Siempre Viva 123");
        Cliente c2 = new Cliente("22222222", "Maria", "Gomez", "Calle Falsa 456");
        Cliente c3 = new Cliente("33333333", "Carlos", "Lopez", "Belgrano 789");

        Cliente.lista.add(c1);
        Cliente.lista.add(c2);
        Cliente.lista.add(c3);

        // ----- 4 Camisetas (2 fútbol + 2 básquetbol) -----
        CamisetaFutbol f1 = new CamisetaFutbol("F001", "Nike", "Boca", "Azul", 5000, "Liga Profesional");
        CamisetaFutbol f2 = new CamisetaFutbol("F002", "Adidas", "River", "Blanco", 5500, "Copa Libertadores");
        CamisetaBasquetbol b1 = new CamisetaBasquetbol("B001", "Nike", "Lakers", "Amarillo", 6000, "NBA");
        CamisetaBasquetbol b2 = new CamisetaBasquetbol("B002", "Adidas", "Bulls", "Rojo", 6200, "NBA");

        Camiseta.lista.add(f1);
        Camiseta.lista.add(f2);
        Camiseta.lista.add(b1);
        Camiseta.lista.add(b2);

        // ----- 3 Órdenes -----
        OrdenCompra o1 = new OrdenCompra(c1);
        o1.agregarCamiseta(f1, 2);
        o1.agregarCamiseta(b1, 1);
        OrdenCompra.lista.add(o1);

        OrdenCompra o2 = new OrdenCompra(c2);
        o2.agregarCamiseta(f2, 1);
        o2.agregarCamiseta(b2, 3);
        OrdenCompra.lista.add(o2);

        OrdenCompra o3 = new OrdenCompra(c3);
        o3.agregarCamiseta(f1, 1);
        o3.agregarCamiseta(f2, 1);
        o3.agregarCamiseta(b1, 2);
        OrdenCompra.lista.add(o3);
    }
}