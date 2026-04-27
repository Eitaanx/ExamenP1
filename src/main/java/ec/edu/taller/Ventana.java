package ec.edu.taller;
import javax.swing.*;
import java.awt.event.ComponentAdapter;
import java.util.List;

public class Ventana extends JFrame {
    private JPanel panelPrincipal;
    private JTextField txtCodigo;
    private JComboBox<String> cbTipo;
    private JComboBox<String> cbPrioridad;
    private JTextArea descripciónTextArea;
    private JList<String> listaIncidentes;
    private JButton btnRegistrarIncidente;
    private JButton btnsiguienteIncidente;
    private JButton atenderIncidenteButton;
    private JButton btnlistarIncidente;
    private JLabel lblMensajes;


    private GestorIncidentes gestor;
    private DefaultListModel<String> modeloLista;

    public Ventana() {
        gestor = new GestorIncidentes(10);
        modeloLista = new DefaultListModel<>();
        listaIncidentes.setModel(modeloLista);

        // 2. Configuración de la ventana
        setContentPane(panelPrincipal);
        setTitle("Sistema de Seguridad - Eitan Chasiquiza");
        setSize(600, 500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // 3. Listeners (Aquí es donde ocurre la magia)

        btnRegistrarIncidente.addActionListener(e -> {
            String cod = txtCodigo.getText();
            String tipo = cbTipo.getSelectedItem().toString();
            String prio = cbPrioridad.getSelectedItem().toString();
            String desc = descripciónTextArea.getText();

            IncidenteSeguridad nuevo = new IncidenteSeguridad(cod, tipo, desc, prio);

            if (gestor.registrarIncidente(nuevo)) {
                JOptionPane.showMessageDialog(this, "Registrado con éxito");
                limpiarCampos();
            } else {
                JOptionPane.showMessageDialog(this, "Error: Código duplicado o cola llena", "Error", JOptionPane.ERROR_MESSAGE);
            }
        });

        atenderIncidenteButton.addActionListener(e -> {
            IncidenteSeguridad atendido = gestor.atenderSiguienteIncidente();
            if (atendido != null) {
                JOptionPane.showMessageDialog(this, "Atendiendo a: " + atendido.getCodigo() + "\nEstado: " + atendido.getEstado());
                actualizarLista();
            } else {
                JOptionPane.showMessageDialog(this, "No hay incidentes en cola.");
            }
        });

        btnsiguienteIncidente.addActionListener(e -> {
            IncidenteSeguridad siguiente = gestor.consultarSiguienteIncidente();
            if (siguiente != null) {
                JOptionPane.showMessageDialog(this, "El próximo es: " + siguiente.getCodigo());
            } else {
                JOptionPane.showMessageDialog(this, "La cola está vacía.");
            }
        });

        btnlistarIncidente.addActionListener(e -> {
            actualizarLista();
        });
        listaIncidentes.addComponentListener(new ComponentAdapter() {
        });
    }

    private void actualizarLista() {
        modeloLista.clear();
        List<IncidenteSeguridad> incidentes = gestor.listarIncidentes();
        for (IncidenteSeguridad i : incidentes) {
            modeloLista.addElement(i.toString());
        }
    }

    private void limpiarCampos() {
        txtCodigo.setText("");
        descripciónTextArea.setText("");
    }

    public static void main(String[] args) {
        JFrame frame = new Ventana();
        frame.setVisible(true);
    }

}




