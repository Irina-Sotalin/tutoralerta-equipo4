package tutoralerta;

import java.awt.BorderLayout;
import java.awt.Component;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.GridLayout;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import javax.swing.BorderFactory;
import javax.swing.DefaultComboBoxModel;
import javax.swing.DefaultListCellRenderer;
import javax.swing.JComboBox;
import javax.swing.JLabel;
import javax.swing.JList;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;

/**
 * HU-B4: ficha de un estudiante con su porcentaje de asistencia, su promedio, todas sus notas y las
 * fechas en que faltó. Es solo de consulta: no se puede modificar nada desde esta pantalla.
 */
public class PanelFicha extends JPanel {

    private static final long serialVersionUID = 1L;
    private final Repositorio repo;

    private final DefaultComboBoxModel<Estudiante> modeloCombo = new DefaultComboBoxModel<>();
    private final JComboBox<Estudiante> combo = new JComboBox<>(modeloCombo);

    private final JLabel lblAsistencia = new JLabel("Sin datos");
    private final JLabel lblPromedio = new JLabel("Sin notas");

    private final DefaultTableModel modeloNotas = new DefaultTableModel(
            new Object[]{"Evaluación", "Fecha", "Nota"}, 0) {
        private static final long serialVersionUID = 1L;

        @Override
        public boolean isCellEditable(int fila, int columna) {
            return false;
        }
    };

    private final DefaultTableModel modeloFaltas = new DefaultTableModel(
            new Object[]{"Fecha en que faltó"}, 0) {
        private static final long serialVersionUID = 1L;

        @Override
        public boolean isCellEditable(int fila, int columna) {
            return false;
        }
    };

    private boolean cargando = false;

    public PanelFicha(Repositorio repo) {
        this.repo = repo;
        setLayout(new BorderLayout(8, 8));
        setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        combo.setRenderer(new DefaultListCellRenderer() {
            private static final long serialVersionUID = 1L;

            @Override
            public Component getListCellRendererComponent(JList<?> lista, Object valor, int indice,
                    boolean seleccionado, boolean conFoco) {
                super.getListCellRendererComponent(lista, valor, indice, seleccionado, conFoco);
                if (valor instanceof Estudiante) {
                    Estudiante e = (Estudiante) valor;
                    setText(e.getApellidos() + " " + e.getNombres() + " (" + e.getCedula() + ")");
                }
                return this;
            }
        });
        combo.addActionListener(e -> {
            if (!cargando) {
                Mensajes.proteger(this, this::mostrar);
            }
        });

        JPanel seleccion = new JPanel(new FlowLayout(FlowLayout.LEFT));
        seleccion.add(new JLabel("Estudiante:"));
        seleccion.add(combo);

        Font grande = lblAsistencia.getFont().deriveFont(Font.BOLD, 18f);
        lblAsistencia.setFont(grande);
        lblPromedio.setFont(grande);
        JPanel resumen = new JPanel(new GridLayout(2, 2, 8, 4));
        resumen.setBorder(BorderFactory.createTitledBorder("Resumen"));
        resumen.add(new JLabel("Porcentaje de asistencia:"));
        resumen.add(lblAsistencia);
        resumen.add(new JLabel("Promedio de notas (sobre 20):"));
        resumen.add(lblPromedio);

        JPanel norte = new JPanel(new BorderLayout());
        norte.add(seleccion, BorderLayout.NORTH);
        norte.add(resumen, BorderLayout.CENTER);

        JTable tablaNotas = new JTable(modeloNotas);
        JScrollPane scrollNotas = new JScrollPane(tablaNotas);
        scrollNotas.setBorder(BorderFactory.createTitledBorder("Notas (de la más reciente a la más antigua)"));
        JTable tablaFaltas = new JTable(modeloFaltas);
        JScrollPane scrollFaltas = new JScrollPane(tablaFaltas);
        scrollFaltas.setBorder(BorderFactory.createTitledBorder("Faltas (de la más reciente a la más antigua)"));

        JPanel tablas = new JPanel(new GridLayout(1, 2, 10, 0));
        tablas.add(scrollNotas);
        tablas.add(scrollFaltas);

        add(norte, BorderLayout.NORTH);
        add(tablas, BorderLayout.CENTER);

        refrescar();
    }

    /** Vuelve a cargar la lista de estudiantes y la ficha del estudiante elegido. */
    public final void refrescar() {
        Estudiante anterior = (Estudiante) combo.getSelectedItem();
        cargando = true;
        modeloCombo.removeAllElements();
        Estudiante aSeleccionar = null;
        for (Estudiante e : repo.listarEstudiantes()) {
            modeloCombo.addElement(e);
            if (anterior != null && e.getCedula().equals(anterior.getCedula())) {
                aSeleccionar = e;
            }
        }
        if (aSeleccionar != null) {
            combo.setSelectedItem(aSeleccionar);
        }
        cargando = false;
        mostrar();
    }

    private void mostrar() {
        modeloNotas.setRowCount(0);
        modeloFaltas.setRowCount(0);
        Estudiante e = (Estudiante) combo.getSelectedItem();
        if (e == null) {
            lblAsistencia.setText("Sin datos");
            lblPromedio.setText("Sin notas");
            return;
        }

        // asistencia
        int registradas = repo.sesiones().size();
        int presentes = 0;
        for (Map<String, Boolean> sesion : repo.sesiones().values()) {
            if (Boolean.TRUE.equals(sesion.get(e.getCedula()))) {
                presentes++;
            }
        }
        lblAsistencia.setText(EstadisticaAsistencia.porcentaje(registradas, presentes));

        // notas y promedio
        List<FichaEstudiante.NotaFicha> notas = FichaEstudiante.notas(repo, e.getCedula());
        List<BigDecimal> valores = new ArrayList<>();
        for (FichaEstudiante.NotaFicha n : notas) {
            valores.add(n.getNota());
            modeloNotas.addRow(new Object[]{n.getEvaluacion(), Validador.formatear(n.getFecha()),
                n.getNota().toPlainString().replace('.', ',')});
        }
        lblPromedio.setText(EstadisticaNotas.promedio(valores));

        // faltas
        for (LocalDate fecha : FichaEstudiante.fechasDeFalta(repo, e.getCedula())) {
            modeloFaltas.addRow(new Object[]{Validador.formatear(fecha)});
        }
    }
}
