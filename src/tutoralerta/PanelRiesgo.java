package tutoralerta;

import java.awt.BorderLayout;
import javax.swing.BorderFactory;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;

/**
 * HU-B5: pantalla de la lista de riesgo. Muestra a los estudiantes en riesgo alto y medio en el orden
 * que entrega ListaRiesgo. Es solo de consulta.
 */
public class PanelRiesgo extends JPanel {

    private static final long serialVersionUID = 1L;
    private static final String SIN_RIESGO = "No hay estudiantes en riesgo alto o medio.";

    private final Repositorio repo;

    private final DefaultTableModel modelo = new DefaultTableModel(
            new Object[]{"Nivel", "Apellidos", "Nombres", "Asistencia", "Promedio"}, 0) {
        private static final long serialVersionUID = 1L;

        @Override
        public boolean isCellEditable(int fila, int columna) {
            return false;
        }
    };

    private final JLabel resumen = new JLabel();

    public PanelRiesgo(Repositorio repo) {
        this.repo = repo;
        setLayout(new BorderLayout(8, 8));
        setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        JTable tabla = new JTable(modelo);
        tabla.getTableHeader().setReorderingAllowed(false);
        JScrollPane scroll = new JScrollPane(tabla);
        scroll.setBorder(BorderFactory.createTitledBorder("Estudiantes a citar (primero riesgo alto)"));

        add(scroll, BorderLayout.CENTER);
        add(resumen, BorderLayout.SOUTH);

        refrescar();
    }

    /** Vuelve a calcular la lista con los datos guardados. */
    public final void refrescar() {
        Mensajes.proteger(this, () -> {
            modelo.setRowCount(0);
            for (ListaRiesgo.Fila f : ListaRiesgo.armar(repo)) {
                modelo.addRow(new Object[]{f.getNivel(), f.getEstudiante().getApellidos(),
                    f.getEstudiante().getNombres(), f.getAsistencia(), f.getPromedio()});
            }
            resumen.setText(modelo.getRowCount() == 0 ? SIN_RIESGO
                    : "Estudiantes en la lista: " + modelo.getRowCount());
        });
    }
}
