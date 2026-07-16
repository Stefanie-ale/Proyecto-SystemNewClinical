package INFRAESTRUCTURE;

import java.awt.Color;
import java.awt.Component;
import java.awt.Font;

import javax.swing.BorderFactory;
import javax.swing.JLabel;
import javax.swing.JTable;
import javax.swing.SwingConstants;
import javax.swing.table.DefaultTableCellRenderer;

 public class PrioridadRenderer extends DefaultTableCellRenderer {
        @Override
        public Component getTableCellRendererComponent(JTable table, Object value,
                boolean isSelected, boolean hasFocus, int row, int column) {
            JLabel label = (JLabel) super.getTableCellRendererComponent(
                    table, value, isSelected, hasFocus, row, column);
 
            label.setHorizontalAlignment(SwingConstants.CENTER);
            label.setFont(new Font("Centhury Gothic", Font.BOLD, 12));
            label.setOpaque(true);
            label.setBorder(BorderFactory.createEmptyBorder(2, 8, 2, 8));
 
            String texto = String.valueOf(value);
            Color color;
            switch (texto) {
                case "Alta":     color = AppStyle.getRojoAlta(); break;
                case "Moderada": color = AppStyle.getNaranjaMod(); break;
                case "Leve":     color = AppStyle.getAmarilloLeve(); break;
                default:         color = AppStyle.getVerdeBaja(); break;
            }
 
            if (isSelected) {
                label.setBackground(color);
                label.setForeground(AppStyle.getBlanco());
            } else {
                label.setBackground(AppStyle.getBlanco());
                label.setForeground(color);
            }
            return label;
        }
    }

