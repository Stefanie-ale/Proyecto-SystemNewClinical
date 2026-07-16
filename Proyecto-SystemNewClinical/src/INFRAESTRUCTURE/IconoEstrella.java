package INFRAESTRUCTURE;
import java.awt.Dimension;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.Polygon;
import java.awt.Color;
import java.awt.RenderingHints;
import javax.swing.JComponent;

public class IconoEstrella extends JComponent {

        private Color color;
        private final int tamano;
 
        public IconoEstrella(int tamano) {
            this.tamano = tamano;
            setPreferredSize(new Dimension(tamano, tamano));
        }
 
        public void setColor(Color color) {
            this.color = color;
            repaint();
        }
 
        @Override
        protected void paintComponent(Graphics g) {
            super.paintComponent(g);
            Graphics2D g2 = (Graphics2D) g.create();
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            g2.setColor(color);
 
            int cx = getWidth() / 2;
            int cy = getHeight() / 2;
            int radioExterno = Math.min(getWidth(), getHeight()) / 2 - 2;
            int radioInterno = (int) (radioExterno * 0.42);
 
            Polygon estrella = new Polygon();
            for (int i = 0; i < 10; i++) {
                double angulo = Math.PI / 2 * 3 + i * Math.PI / 5; // empieza apuntando hacia arriba
                int radio = (i % 2 == 0) ? radioExterno : radioInterno;
                int x = cx + (int) (radio * Math.cos(angulo));
                int y = cy + (int) (radio * Math.sin(angulo));
                estrella.addPoint(x, y);
            }
 
            g2.fillPolygon(estrella);
            g2.dispose();
        }
    }

