package camisetasdep;

import java.awt.Graphics;
import java.awt.Image;
import java.net.URL;
import javax.swing.ImageIcon;
import javax.swing.JPanel;

public class FondoPanel extends JPanel {
    private Image imagen;

    public FondoPanel() {
        // Ahora que la imagen está en el mismo paquete que este código, 
        // solo ponemos el nombre del archivo.
        URL url = getClass().getResource("uno.jpg"); 
        
        // Si por alguna razón la ruta falla, probamos la ruta absoluta dentro del JAR
        if (url == null) {
            url = getClass().getResource("/camisetasdep/uno.jpg");
        }

        System.out.println("Resultado de imagen: " + url);

        if (url != null) {
            imagen = new ImageIcon(url).getImage();
        } else {
            System.out.println("¡ERROR! No se encontró la imagen.");
        }
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g); 
        if (imagen != null) {
            g.drawImage(imagen, 0, 0, getWidth(), getHeight(), this); 
        }
    }
}