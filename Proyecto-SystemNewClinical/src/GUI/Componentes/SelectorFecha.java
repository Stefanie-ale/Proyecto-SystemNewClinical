package GUI.Componentes;

import javax.swing.*;

import INFRAESTRUCTURE.AppStyle;

import java.awt.*;
import java.time.LocalDate;
import java.time.YearMonth;
import java.time.format.DateTimeFormatter;
import java.time.format.TextStyle;
import java.util.Locale;


public class SelectorFecha extends JPanel {

    private JTextField campoFecha;
    private JButton btnAbrirCalendario;
    private LocalDate fechaSeleccionada;


    private static final DateTimeFormatter FORMATO = DateTimeFormatter.ofPattern("dd/MM/yyyy");

    public SelectorFecha() {
        setLayout(new BorderLayout(5, 0));
        setOpaque(false);

        campoFecha = new JTextField(10);
        campoFecha.setEditable(false); // Solo se llena desde el calendario, evita fechas mal escritas
        campoFecha.setText("Seleccionar fecha...");

        btnAbrirCalendario = new JButton("📅");
        btnAbrirCalendario.setFocusPainted(false);
        btnAbrirCalendario.setBackground(AppStyle.getAzulOscuro());
        btnAbrirCalendario.setForeground(Color.WHITE);
        btnAbrirCalendario.addActionListener(e -> mostrarPopupCalendario());

        add(campoFecha, BorderLayout.CENTER);
        add(btnAbrirCalendario, BorderLayout.EAST);
    }

    public LocalDate getFecha() {
        return fechaSeleccionada;
    }

    public void setFecha(LocalDate fecha) {
        this.fechaSeleccionada = fecha;
        campoFecha.setText(fecha != null ? fecha.format(FORMATO) : "Seleccionar fecha...");
    }

    private void mostrarPopupCalendario() {
        JPopupMenu popup = new JPopupMenu();
        JPanel panelCalendario = construirPanelCalendario(popup,
                fechaSeleccionada != null ? YearMonth.from(fechaSeleccionada) : YearMonth.now());
        popup.add(panelCalendario);
        popup.show(btnAbrirCalendario, 0, btnAbrirCalendario.getHeight());
    }

    private JPanel construirPanelCalendario(JPopupMenu popup, YearMonth mesMostrado) {
        JPanel panelPrincipal = new JPanel(new BorderLayout(5, 5));
        panelPrincipal.setBorder(BorderFactory.createEmptyBorder(8, 8, 8, 8));
        panelPrincipal.setBackground(Color.WHITE);

        // ---------- Encabezado: mes/año + flechas de navegación ----------
        JPanel panelEncabezado = new JPanel(new BorderLayout());
        panelEncabezado.setBackground(Color.WHITE);

        String nombreMes = mesMostrado.getMonth().getDisplayName(TextStyle.FULL, new Locale("es", "ES"));

        // El label de mes/año ahora es un botón: al hacer clic se abre el selector de año
        JButton lblMesAnio = new JButton(capitalizar(nombreMes) + " " + mesMostrado.getYear());
        lblMesAnio.setFont(new Font("Arial", Font.BOLD, 14));
        lblMesAnio.setForeground(AppStyle.getAzulOscuro());
        lblMesAnio.setBackground(Color.WHITE);
        lblMesAnio.setBorder(BorderFactory.createEmptyBorder(2, 6, 2, 6));
        lblMesAnio.setFocusPainted(false);
        lblMesAnio.setHorizontalAlignment(SwingConstants.CENTER);
        lblMesAnio.setToolTipText("Clic para elegir el año");
        lblMesAnio.addActionListener(e -> {
            popup.setVisible(false);
            JPopupMenu nuevoPopup = new JPopupMenu();
            nuevoPopup.add(construirPanelSelectorAnio(nuevoPopup, mesMostrado));
            nuevoPopup.show(btnAbrirCalendario, 0, btnAbrirCalendario.getHeight());
        });

        JButton btnAnterior = new JButton("◀");
        JButton btnSiguiente = new JButton("▶");
        estilizarBotonNavegacion(btnAnterior);
        estilizarBotonNavegacion(btnSiguiente);

        btnAnterior.addActionListener(e -> {
            popup.setVisible(false);
            JPopupMenu nuevoPopup = new JPopupMenu();
            nuevoPopup.add(construirPanelCalendario(nuevoPopup, mesMostrado.minusMonths(1)));
            nuevoPopup.show(btnAbrirCalendario, 0, btnAbrirCalendario.getHeight());
        });

        btnSiguiente.addActionListener(e -> {
            popup.setVisible(false);
            JPopupMenu nuevoPopup = new JPopupMenu();
            nuevoPopup.add(construirPanelCalendario(nuevoPopup, mesMostrado.plusMonths(1)));
            nuevoPopup.show(btnAbrirCalendario, 0, btnAbrirCalendario.getHeight());
        });

        panelEncabezado.add(btnAnterior, BorderLayout.WEST);
        panelEncabezado.add(lblMesAnio, BorderLayout.CENTER);
        panelEncabezado.add(btnSiguiente, BorderLayout.EAST);

        // ---------- Grilla de días ----------
        JPanel panelDias = new JPanel(new GridLayout(0, 7, 2, 2));
        panelDias.setBackground(Color.WHITE);

        String[] diasSemana = {"L", "M", "M", "J", "V", "S", "D"};
        for (String d : diasSemana) {
            JLabel lbl = new JLabel(d, SwingConstants.CENTER);
            lbl.setFont(new Font("Arial", Font.BOLD, 11));
            lbl.setForeground(AppStyle.getRosa().darker());
            panelDias.add(lbl);
        }

        LocalDate primerDiaMes = mesMostrado.atDay(1);
        int espaciosVacios = primerDiaMes.getDayOfWeek().getValue() - 1; // Lunes = 1
        for (int i = 0; i < espaciosVacios; i++) {
            panelDias.add(new JLabel(""));
        }

        int diasEnMes = mesMostrado.lengthOfMonth();
        for (int dia = 1; dia <= diasEnMes; dia++) {
            LocalDate fechaDelBoton = mesMostrado.atDay(dia);
            JButton btnDia = new JButton(String.valueOf(dia));
            btnDia.setMargin(new Insets(2, 2, 2, 2));
            btnDia.setFocusPainted(false);

            boolean esHoy = fechaDelBoton.equals(LocalDate.now());
            boolean esSeleccionado = fechaDelBoton.equals(fechaSeleccionada);

            if (esSeleccionado) {
                btnDia.setBackground(AppStyle.getAzulOscuro()
                );
                btnDia.setForeground(Color.WHITE);
            } else if (esHoy) {
                btnDia.setBackground(AppStyle.getRosa());
                btnDia.setForeground(Color.WHITE);
            } else {
                btnDia.setBackground(Color.WHITE);
            }

            btnDia.addActionListener(e -> {
                setFecha(fechaDelBoton);
                popup.setVisible(false);
            });

            panelDias.add(btnDia);
        }

        panelPrincipal.add(panelEncabezado, BorderLayout.NORTH);
        panelPrincipal.add(panelDias, BorderLayout.CENTER);
        panelPrincipal.setPreferredSize(new Dimension(260, 220));

        return panelPrincipal;
    }

    /**
     * Panel para elegir el año directamente, en bloques de 12 años,
     * con flechas para saltar de década en década.
     */
    private JPanel construirPanelSelectorAnio(JPopupMenu popup, YearMonth mesReferencia) {
        JPanel panelPrincipal = new JPanel(new BorderLayout(5, 5));
        panelPrincipal.setBorder(BorderFactory.createEmptyBorder(8, 8, 8, 8));
        panelPrincipal.setBackground(Color.WHITE);

        int anioActual = mesReferencia.getYear();
        // Década que contiene el año actual (bloques de 12 para llenar una grilla 3x4)
        int anioInicioBloque = (anioActual / 12) * 12;

        // ---------- Encabezado con navegación de bloques de años ----------
        JPanel panelEncabezado = new JPanel(new BorderLayout());
        panelEncabezado.setBackground(Color.WHITE);

        JLabel lblRango = new JLabel(
                anioInicioBloque + " - " + (anioInicioBloque + 11), SwingConstants.CENTER);
        lblRango.setFont(new Font("Arial", Font.BOLD, 14));
        lblRango.setForeground(AppStyle.getAzulOscuro());

        JButton btnAnterior = new JButton("◀");
        JButton btnSiguiente = new JButton("▶");
        estilizarBotonNavegacion(btnAnterior);
        estilizarBotonNavegacion(btnSiguiente);

        btnAnterior.addActionListener(e -> {
            popup.setVisible(false);
            JPopupMenu nuevoPopup = new JPopupMenu();
            nuevoPopup.add(construirPanelSelectorAnio(nuevoPopup, mesReferencia.minusYears(12)));
            nuevoPopup.show(btnAbrirCalendario, 0, btnAbrirCalendario.getHeight());
        });

        btnSiguiente.addActionListener(e -> {
            popup.setVisible(false);
            JPopupMenu nuevoPopup = new JPopupMenu();
            nuevoPopup.add(construirPanelSelectorAnio(nuevoPopup, mesReferencia.plusYears(12)));
            nuevoPopup.show(btnAbrirCalendario, 0, btnAbrirCalendario.getHeight());
        });

        panelEncabezado.add(btnAnterior, BorderLayout.WEST);
        panelEncabezado.add(lblRango, BorderLayout.CENTER);
        panelEncabezado.add(btnSiguiente, BorderLayout.EAST);


        JPanel panelAnios = new JPanel(new GridLayout(4, 3, 4, 4));
        panelAnios.setBackground(Color.WHITE);

        for (int i = 0; i < 12; i++) {
            int anio = anioInicioBloque + i;
            JButton btnAnio = new JButton(String.valueOf(anio));
            btnAnio.setFocusPainted(false);
            btnAnio.setMargin(new Insets(4, 4, 4, 4));

            boolean esAnioActual = (anio == LocalDate.now().getYear());
            boolean esAnioSeleccionado = (anio == anioActual);

            if (esAnioSeleccionado) {
                btnAnio.setBackground(AppStyle.getAzulOscuro());
                btnAnio.setForeground(Color.WHITE);
            } else if (esAnioActual) {
                btnAnio.setBackground(AppStyle.getRosa());
                btnAnio.setForeground(Color.WHITE);
            } else {
                btnAnio.setBackground(Color.WHITE);
            }

            final int anioFinal = anio;
            btnAnio.addActionListener(e -> {
                popup.setVisible(false);
                JPopupMenu nuevoPopup = new JPopupMenu();
                YearMonth nuevoMes = YearMonth.of(anioFinal, mesReferencia.getMonth());
                nuevoPopup.add(construirPanelCalendario(nuevoPopup, nuevoMes));
                nuevoPopup.show(btnAbrirCalendario, 0, btnAbrirCalendario.getHeight());
            });

            panelAnios.add(btnAnio);
        }

        panelPrincipal.add(panelEncabezado, BorderLayout.NORTH);
        panelPrincipal.add(panelAnios, BorderLayout.CENTER);
        panelPrincipal.setPreferredSize(new Dimension(260, 220));

        return panelPrincipal;
    }

    private void estilizarBotonNavegacion(JButton btn) {
        btn.setFocusPainted(false);
        btn.setBackground(Color.WHITE);
        btn.setBorder(BorderFactory.createEmptyBorder(2, 8, 2, 8));
    }

    private String capitalizar(String texto) {
        if (texto == null || texto.isEmpty()) return texto;
        return texto.substring(0, 1).toUpperCase() + texto.substring(1);
    }
}

