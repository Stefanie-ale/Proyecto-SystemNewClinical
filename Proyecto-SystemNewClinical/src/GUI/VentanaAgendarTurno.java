package GUI;

import javax.swing.*;
import javax.swing.border.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;
import CONTROLADOR.SystemController;
import INFRAESTRUCTURE.AppException;
import INFRAESTRUCTURE.AppStyle;
import INFRAESTRUCTURE.RoundedPanel;
import MODEL.Turno;

public class VentanaAgendarTurno extends JFrame {

    private SystemController controlador;

    // Formulario de agendar (sin doctor, se asigna automático por especialidad)
    private JTextField txtCedulaPaciente = new JTextField(15);
    private JTextField txtSintoma = new JTextField(20);
    private JComboBox<String> comboGravedad = new JComboBox<>(
            new String[]{"1 (Baja)", "2 (Leve)", "3 (Moderada)", "4 (Alta)"});

    // Tabla de turnos
    private JTable tablaTurnos;
    private DefaultTableModel modeloTabla;

    public VentanaAgendarTurno(SystemController controlador) {
        this.controlador = controlador;
        setTitle("Agendar / Gestionar Turnos");

        JPanel panelPrincipal = new JPanel(new BorderLayout(0, 16));
        panelPrincipal.setBackground(AppStyle.getRosaClaro());
        panelPrincipal.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        setContentPane(panelPrincipal);

        panelPrincipal.add(buildFormularioAgendar(), BorderLayout.NORTH);
        panelPrincipal.add(buildTabla(), BorderLayout.CENTER);
        panelPrincipal.add(buildFooterCancelar(), BorderLayout.SOUTH);

        cargarTurnos();

        setSize(880, 640);
        setLocationRelativeTo(null);
    }

    // ---------------- Formulario para agendar un turno nuevo ----------------
    private JPanel buildFormularioAgendar() {
        RoundedPanel card = new RoundedPanel(new GridBagLayout(), 18, AppStyle.getBlanco());
        card.setBorder(BorderFactory.createCompoundBorder(
                new LineBorder(AppStyle.getRosaClaro2(), 1, true),
                BorderFactory.createEmptyBorder(18, 22, 18, 22)));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(6, 6, 6, 6);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        gbc.gridx = 0; gbc.gridy = 0;
        card.add(AppStyle.fieldLabel("Cédula del paciente"), gbc);
        gbc.gridx = 1;
        card.add(txtCedulaPaciente, gbc);

        gbc.gridx = 0; gbc.gridy = 1;
        card.add(AppStyle.fieldLabel("Síntoma"), gbc);
        gbc.gridx = 1;
        card.add(txtSintoma, gbc);

        gbc.gridx = 0; gbc.gridy = 2;
        card.add(AppStyle.fieldLabel("Gravedad"), gbc);
        gbc.gridx = 1;
        card.add(comboGravedad, gbc);

        JButton btnAgendar = new JButton("Agendar turno");
        btnAgendar.setFont(new Font("Century Gothic", Font.BOLD, 13));
        btnAgendar.setBackground(AppStyle.getAzulOscuro());
        btnAgendar.setForeground(AppStyle.getBlanco());
        btnAgendar.setFocusPainted(false);
        btnAgendar.addActionListener(e -> agendarTurno());

        gbc.gridx = 0; gbc.gridy = 3; gbc.gridwidth = 2;
        gbc.insets = new Insets(14, 6, 6, 6);
        card.add(btnAgendar, gbc);

        return card;
    }

    private void agendarTurno() {
        String cedula = txtCedulaPaciente.getText().trim();
        String sintoma = txtSintoma.getText().trim();
        int gravedad = comboGravedad.getSelectedIndex() + 1;

        if (cedula.isEmpty() || sintoma.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Completa cédula y síntoma antes de agendar.",
                    "Campos requeridos", JOptionPane.WARNING_MESSAGE);
            return;
        }

        try {
            String mensaje = controlador.agendarTurno(cedula, sintoma, gravedad);
            JOptionPane.showMessageDialog(this, mensaje, "Éxito", JOptionPane.INFORMATION_MESSAGE);
            txtCedulaPaciente.setText("");
            txtSintoma.setText("");
            cargarTurnos();
        } catch (AppException ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Error al agendar",
                    JOptionPane.ERROR_MESSAGE);
        }
    }

    // ---------------- Tabla de turnos existentes ----------------
    private JScrollPane buildTabla() {
        String[] columnas = {"ID Turno", "Paciente", "Doctor", "Urgencia", "Fecha Registro"};
        modeloTabla = new DefaultTableModel(columnas, 0) {
            @Override
            public boolean isCellEditable(int row, int col) {
                return false;
            }
        };

        tablaTurnos = new JTable(modeloTabla);
        tablaTurnos.setRowHeight(28);
        tablaTurnos.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        tablaTurnos.getTableHeader().setFont(new Font("Segoe UI", Font.BOLD, 13));
        tablaTurnos.getTableHeader().setBackground(AppStyle.getAzulOscuro());
        tablaTurnos.getTableHeader().setForeground(AppStyle.getBlanco());
        tablaTurnos.setSelectionBackground(AppStyle.getRosa());

        JScrollPane scroll = new JScrollPane(tablaTurnos);
        scroll.setBorder(new LineBorder(AppStyle.getRosaClaro2(), 1, true));
        return scroll;
    }

    private void cargarTurnos() {
        modeloTabla.setRowCount(0);
        List<Turno> turnos = controlador.obtenerTodosLosTurnos();

        for (Turno t : turnos) {
            modeloTabla.addRow(new Object[]{
                t.getId(),
                t.getPaciente().getNombre(),
                t.getDoctor().getNombre(),
                t.getPrioridad(),
                t.getHoraRegistro()
            });
        }
    }

    // ---------------- Footer: actualizar + cancelar ----------------
    private JPanel buildFooterCancelar() {
        JPanel footer = new JPanel(new FlowLayout(FlowLayout.RIGHT, 10, 4));
        footer.setBackground(AppStyle.getRosaClaro());

        JButton btnActualizar = new JButton("Actualizar lista");
        btnActualizar.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        btnActualizar.setBackground(AppStyle.getBlanco());
        btnActualizar.setForeground(AppStyle.getTextoSuave());
        btnActualizar.setFocusPainted(false);
        btnActualizar.addActionListener(e -> cargarTurnos());

        JButton btnCancelarTurno = new JButton("Cancelar turno seleccionado");
        btnCancelarTurno.setFont(new Font("Segoe UI", Font.BOLD, 13));
        btnCancelarTurno.setBackground(AppStyle.getRosa());
        btnCancelarTurno.setForeground(AppStyle.getBlanco());
        btnCancelarTurno.setFocusPainted(false);
        btnCancelarTurno.addActionListener(e -> cancelarTurnoSeleccionado());

        footer.add(btnActualizar);
        footer.add(btnCancelarTurno);
        return footer;
    }

    private void cancelarTurnoSeleccionado() {
        int filaSeleccionada = tablaTurnos.getSelectedRow();
        if (filaSeleccionada == -1) {
            JOptionPane.showMessageDialog(this, "Selecciona un turno de la tabla primero.",
                    "Sin selección", JOptionPane.WARNING_MESSAGE);
            return;
        }

        String idTurno = modeloTabla.getValueAt(filaSeleccionada, 0).toString();

        int confirmacion = JOptionPane.showConfirmDialog(this,
                "¿Seguro que deseas cancelar el turno " + idTurno + "?",
                "Confirmar cancelación", JOptionPane.YES_NO_OPTION, JOptionPane.WARNING_MESSAGE);

        if (confirmacion == JOptionPane.YES_OPTION) {
            try {
                String mensaje = controlador.cancelarTurno(idTurno);
                JOptionPane.showMessageDialog(this, mensaje, "Éxito", JOptionPane.INFORMATION_MESSAGE);
                cargarTurnos();
            } catch (AppException ex) {
                JOptionPane.showMessageDialog(this, ex.getMessage(), "Error",
                        JOptionPane.ERROR_MESSAGE);
            }
        }
    }
}