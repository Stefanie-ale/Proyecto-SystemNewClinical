package INFRAESTRUCTURE;

import java.awt.Component;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.Rectangle;
import java.awt.RenderingHints;
import java.awt.Shape;
import java.awt.geom.Path2D;

import javax.swing.JPanel;
import javax.swing.JTable;
import javax.swing.table.TableCellRenderer;

    public class EstrellasRenderer extends JPanel implements TableCellRenderer {
        private double calificacion = 0;
        private boolean seleccionado = false;
 
        public EstrellasRenderer() {
            setOpaque(true);
        }
 
        @Override
        public Component getTableCellRendererComponent(JTable table, Object value,
                boolean isSelected, boolean hasFocus, int row, int column) {
            this.calificacion = (value instanceof Double) ? (Double) value : 0.0;
            this.seleccionado = isSelected;
            setBackground(isSelected ? AppStyle.getRosaClaro2() : AppStyle.getBlanco());
            return this;
        }
 
        @Override
        protected void paintComponent(Graphics g) {
            super.paintComponent(g);
            Graphics2D g2 = (Graphics2D) g.create();
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
 
            int totalEstrellas = 5;
            int tamano = 16;
            int espacio = 4;
            int x = 12;
            int y = getHeight() / 2;
 
            for (int i = 0; i < totalEstrellas; i++) {
                double relleno = Math.max(0, Math.min(1, calificacion - i));
                dibujarEstrella(g2, x, y, tamano, relleno);
                x += tamano + espacio;
            }
 
            g2.setColor(AppStyle.getAzulOscuro());
            g2.setFont(new Font("Century Gothic", Font.BOLD, 13));
            String texto = String.format("%.2f", calificacion);
            g2.drawString(texto, x + 6, y + 5);
 
            g2.dispose();
        }
 
        private void dibujarEstrella(Graphics2D g2, int cx, int cy, int size, double relleno) {
            Path2D estrella = crearEstrella(cx, cy, size);
 
            g2.setColor(AppStyle.getDoradoVacio());
            g2.fill(estrella);
 
            if (relleno > 0) {
                Shape clipOriginal = g2.getClip();
                Rectangle recorte = new Rectangle(cx - size, cy - size,
                        (int) Math.round(size * 2 * relleno), size * 2);
                g2.setClip(recorte);
                g2.setColor(AppStyle.getDorado());
                g2.fill(estrella);
                g2.setClip(clipOriginal);
            }
        }
 
        private Path2D crearEstrella(int cx, int cy, int size) {
            Path2D path = new Path2D.Double();
            int puntos = 5;
            double radioExterior = size / 2.0;
            double radioInterior = radioExterior * 0.45;
            double anguloInicial = -Math.PI / 2;
 
            for (int i = 0; i < puntos * 2; i++) {
                double radio = (i % 2 == 0) ? radioExterior : radioInterior;
                double angulo = anguloInicial + i * Math.PI / puntos;
                double px = cx + radio * Math.cos(angulo);
                double py = cy + radio * Math.sin(angulo);
                if (i == 0) path.moveTo(px, py);
                else path.lineTo(px, py);
            }
            path.closePath();
            return path;
        }
    }
 

