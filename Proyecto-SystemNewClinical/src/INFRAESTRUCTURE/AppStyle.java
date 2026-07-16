package INFRAESTRUCTURE;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.util.function.IntConsumer;
import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.border.LineBorder;
import javax.swing.border.TitledBorder;
import javax.swing.border.Border;


import org.w3c.dom.events.MouseEvent;

public class AppStyle {
    // Paleta de colores
    // ---------- Paleta moderna: rosa + azul oscuro ----------
    private static final Color AZUL_OSCURO   = new Color(0x1B, 0x2A, 0x4A);
    private static final Color AZUL_OSCURO_2 = new Color(0x24, 0x34, 0x5C);
    private static final Color ROSA          = new Color(0xE8, 0x5C, 0x8A);
    private static final Color ROSA_CLARO    = new Color(0xFC, 0xE4, 0xEC);
    private static final Color ROSA_CLARO_2  = new Color(0xF9, 0xD3, 0xE0);
    private static final Color BLANCO        = Color.WHITE;
    private static final Color TEXTO_SUAVE   = new Color(0x6B, 0x72, 0x80);
    private static final Color NEGRO_SUAVE   = new Color(0x2C, 0x2C, 0x2C);
    private static final Color VERDE_BAJA   = new Color(0x1F, 0x9E, 0x64);
    private static final Color AMARILLO_LEVE = new Color(0xE8, 0x9B, 0x1C);
    private static final Color NARANJA_MOD  = new Color(0xE0, 0x6C, 0x2C);
    private static final Color ROJO_ALTA    = new Color(0xD9, 0x3A, 0x3A);
    private static final Color DORADO        = new Color(0xF2, 0xA6, 0x1D);
    private static final Color DORADO_VACIO  = new Color(0xE4, 0xE1, 0xDA);
    private static final Color COLOR_FRANJA        = new Color(41, 128, 185);   // Color de la franja superior
    private static final Color COLOR_FRANJA_TEXTO   = Color.WHITE;
    private static final Color COLOR_FONDO          = new Color(245, 247, 250);
    private static final Color COLOR_TARJETA        = Color.WHITE;
    private static final Color COLOR_BORDE_TARJETA  = new Color(225, 228, 232);
    private static final Color COLOR_TITULO_TARJETA = new Color(52, 58, 64);
    private static final Color COLOR_BOTON_PRIMARIO = new Color(41, 128, 185);
    private static final Color COLOR_BOTON_SALIR    = new Color(220, 53, 69);
    private static final Color COLOR_ESTRELLA_ON    = new Color(255, 193, 7);
    private static final Color COLOR_ESTRELLA_OFF   = new Color(206, 212, 218);
   
    private static  final Color GRIS_CLARO = new Color(245, 247, 250);
    private static final Font FUENTE_TITULO   = new Font("Century Gothic ", Font.BOLD, 20);
    private static final Font FUENTE_SUBTITULO = new Font("Century Gothic ", Font.PLAIN, 17);
    private static final Font FUENTE_SECCION  = new Font("Century Gothic ", Font.BOLD, 14);
    private static final Font FUENTE_NORMAL   = new Font("Century Gothic ", Font.PLAIN, 13);
 
    
    public static Font getFuenteTitulo() {
        return FUENTE_TITULO;
    }

    public static Font getFuenteSubtitulo() {
        return FUENTE_SUBTITULO;
    }

    public static Font getFuenteSeccion() {
        return FUENTE_SECCION;
    }

    public static Font getFuenteNormal() {
        return FUENTE_NORMAL;
    }

    public static Color getColorFranja() {
        return COLOR_FRANJA;
    }

    public static Color getColorFranjaTexto() {
        return COLOR_FRANJA_TEXTO;
    }

    public static Color getColorFondo() {
        return COLOR_FONDO;
    }

    public static Color getColorTarjeta() {
        return COLOR_TARJETA;
    }

    public static Color getColorBordeTarjeta() {
        return COLOR_BORDE_TARJETA;
    }

    public static Color getColorTituloTarjeta() {
        return COLOR_TITULO_TARJETA;
    }

    public static Color getColorBotonPrimario() {
        return COLOR_BOTON_PRIMARIO;
    }

    public static Color getColorBotonSalir() {
        return COLOR_BOTON_SALIR;
    }

    public static Color getColorEstrellaOn() {
        return COLOR_ESTRELLA_ON;
    }

    public static Color getColorEstrellaOff() {
        return COLOR_ESTRELLA_OFF;
    }

    public static Color getDorado() {
        return DORADO;
    }

    public static Color getDoradoVacio() {
        return DORADO_VACIO;
    }

    public static Color getVerdeBaja() {
        return VERDE_BAJA;
    }

    public static Color getAmarilloLeve() {
        return AMARILLO_LEVE;
    }

    public static Color getNaranjaMod() {
        return NARANJA_MOD;
    }

    public static Color getRojoAlta() {
        return ROJO_ALTA;
    }

    public static Color getAzulOscuro() {

        return AZUL_OSCURO;
    }

    public static Color getAzulOscuro2() {
        return AZUL_OSCURO_2;
    }

    public static Color getRosa() {
        return ROSA;
    }

    public static Color getRosaClaro() {
        return ROSA_CLARO;
    }

    public static Color getRosaClaro2() {
        return ROSA_CLARO_2;
    }

    public static Color getBlanco() {
        return BLANCO;
    }

    public static Color getTextoSuave() {
        return TEXTO_SUAVE;
    }

    public static Color getNegroSuave() {
        return NEGRO_SUAVE;
    }
     public static Color getGrisClaro() {
        return GRIS_CLARO;
    }


    // Estilo para botones
    public static void aplicarEstiloBoton(JButton btn) {
        btn.setBackground(ROSA_CLARO);
        btn.setForeground(NEGRO_SUAVE);
        btn.setFont(getFuentePrincipal(Font.BOLD, 12));
        btn.setFocusPainted(false);
        btn.setBorder(BorderFactory.createLineBorder(ROSA_CLARO, 2));
    }

    // Estilo para paneles principales
    public static void aplicarEstiloPanel(JPanel panel) {
        panel.setBackground(AZUL_OSCURO);
    }

    public static Font getFuentePrincipal(int estilo, int tamano) {
    return new Font("Segoe UI", estilo, tamano);
}

  public static JButton crearBotonEstilizado(String texto, Color color) {
        JButton boton = new JButton(texto);
        boton.setFont(new Font("Centhury Gothic", Font.BOLD, 13));
        boton.setForeground(Color.WHITE);
        boton.setBackground(color);
        boton.setFocusPainted(false);
        boton.setBorder(new EmptyBorder(10, 16, 10, 16));
        boton.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        boton.setOpaque(true);
        boton.setBorderPainted(false);
        return boton;
    }


    public static JPanel crearContenedorTarjeta(String titulo) {
        JPanel tarjeta = new JPanel();
        tarjeta.setLayout(new BoxLayout(tarjeta, BoxLayout.Y_AXIS));
        tarjeta.setBackground(AppStyle.getColorTarjeta());
        tarjeta.setAlignmentX(Component.LEFT_ALIGNMENT);
 
        TitledBorder borde = BorderFactory.createTitledBorder(
                BorderFactory.createLineBorder(AppStyle.getColorBordeTarjeta(), 1),
                titulo
        );
        borde.setTitleFont(AppStyle.getFuenteSeccion());
        borde.setTitleColor(AppStyle.getColorTituloTarjeta());
 
        tarjeta.setBorder(BorderFactory.createCompoundBorder(
                borde,
                new EmptyBorder(12, 14, 14, 14)
        ));
          tarjeta.setAlignmentX(Component.LEFT_ALIGNMENT);
        tarjeta.setMaximumSize(new Dimension(Integer.MAX_VALUE, Integer.MAX_VALUE));
        return tarjeta;
    }

public static void styleField(JTextField field) {
        field.setFont(new Font("Century Gothic", Font.PLAIN, 13));
        field.setPreferredSize(new Dimension(field.getPreferredSize().width, 34));
        field.setBackground(AppStyle.getRosaClaro());
        field.setForeground(AppStyle.getAzulOscuro());
        field.setCaretColor(AppStyle.getAzulOscuro());
        field.setBorder(BorderFactory.createCompoundBorder(
                new LineBorder(AppStyle.getRosaClaro2(), 1, true),
                BorderFactory.createEmptyBorder(6, 10, 6, 10)));
    }

public static void styleCombo(JComboBox<String> combo) {
    combo.setFont(getFontCampo());
    combo.setBackground(getRosaClaro());
    combo.setForeground(getAzulOscuro());
    combo.setBorder(getBordeCampo());
    combo.setPreferredSize(new Dimension(combo.getPreferredSize().width, 34));
}

public static JLabel fieldLabel(String texto) {
    JLabel label = new JLabel(texto);
    label.setFont(getFontLabel());
    label.setForeground(getAzulOscuro());
    return label;
}
    
public static Font getFontTitulo()     { return new Font("Century Gothic", Font.BOLD, 20); }
public static Font getFontSubtitulo()  { return new Font("Century Gothic", Font.PLAIN, 13); }
public static Font getFontLabel()      { return new Font("Century Gothic", Font.BOLD, 12); }
public static Font getFontCampo()      { return new Font("Century Gothic", Font.PLAIN, 13); }
public static Font getFontBoton()      { return new Font("Century Gothic", Font.BOLD, 13); }

 
public static Border getBordeCampo() {
    return BorderFactory.createCompoundBorder(
            new LineBorder(getRosaClaro2(), 1, true),
            BorderFactory.createEmptyBorder(6, 10, 6, 10));
}

 public static int addTwoFields(JPanel card, GridBagConstraints gbc, int row,
                              String label1, JComponent field1,
                              String label2, JComponent field2) {
        gbc.gridwidth = 1;
        gbc.gridx = 0; gbc.gridy = row;
        card.add(AppStyle.fieldLabel(label1), gbc);
        gbc.gridx = 1; gbc.gridy = row;
        card.add(AppStyle.fieldLabel(label2), gbc);
        row++;
 
        if (field1 instanceof JTextField) AppStyle.styleField((JTextField) field1);  
        if (field2 instanceof JTextField) AppStyle.styleField((JTextField) field2);
        gbc.gridx = 0; gbc.gridy = row;
        card.add(field1, gbc);
        gbc.gridx = 1; gbc.gridy = row;
        card.add(field2, gbc);
        row++;
        return row;
    }
 
    public static int addFullField(JPanel card, GridBagConstraints gbc, int row,
                              String label, JTextField field) {
        gbc.gridx = 0; gbc.gridy = row; gbc.gridwidth = 2;
        card.add(AppStyle.fieldLabel(label), gbc);
        row++;
 
        AppStyle.styleField(field);
        gbc.gridx = 0; gbc.gridy = row; gbc.gridwidth = 2;
        card.add(field, gbc);
        row++;
        return row;
    }

}