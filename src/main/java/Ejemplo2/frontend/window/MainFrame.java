package Ejemplo2.frontend.window;


import java.awt.*;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import javax.swing.*;

import Ejemplo2.frontend.DTOs.CursoDTO;
import Ejemplo2.frontend.DTOs.EstudianteDTO;
import Ejemplo2.frontend.entities.Curso;
import Ejemplo2.frontend.entities.CursoEstudiante;
import Ejemplo2.frontend.webservicesclient.CursoApiClient;
import Ejemplo2.frontend.webservicesclient.EstudianteApiClient;
import Ejemplo2.frontend.webservicesclient.MatricularCursosApiClient;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class MainFrame extends JFrame {
    // Inyección de dependencias de Spring
    @Autowired
    private EstudianteApiClient estudianteService;
    @Autowired
    private CursoApiClient cursoService;
    @Autowired
    private MatricularCursosApiClient estudianteCursoService;

    // Elementos Swing
    private final JTextField txtEstudianteId = new JTextField(10);
    private final JTextField txtCursoId = new JTextField(10);
    private JComboBox<String> comboEstudiantes;
    private JComboBox<String> comboCursos;
    private final JTextArea txtOutput = new JTextArea(5, 30);
    private final Map<String, Integer> estudianteIdMap = new HashMap<>();
    private final Map<String, Integer> cursoIdMap = new HashMap<>();

    public MainFrame() {
        setSize(800, 300);
    }

    public void initializeUI() {
        setTitle("Matrícula de Cursos (Spring Boot + Swing)");
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLayout(new BorderLayout(10, 10)); // Usamos BorderLayout

        java.util.List<EstudianteDTO> estudianteDTOList = estudianteService.getEstudiantes();
        java.util.List<CursoDTO> cursoDTOList = cursoService.getCursos();

        // Creamos el JComboBox usando un DefaultComboBoxModel para llenarlo fácilmente
        DefaultComboBoxModel<String> modeloEstudiantes = new DefaultComboBoxModel<>();
        for (EstudianteDTO estudiante : estudianteDTOList) {
            String displayKey = String.format("%s, %s",
                    estudiante.getApellidos(),
                    estudiante.getNombres());
            modeloEstudiantes.addElement(displayKey);
            estudianteIdMap.put(displayKey, estudiante.getIdEstudiante());
        }
        comboEstudiantes = new JComboBox<>(modeloEstudiantes);

        DefaultComboBoxModel<String> modeloCursos = new DefaultComboBoxModel<>();
        for (CursoDTO c : cursoDTOList) {
            String displayKey = String.format("%s, %s",
                    c.getCodigo(),
                    c.getNombre());
            modeloCursos.addElement(displayKey );
            cursoIdMap.put(displayKey, c.getIdCurso());
        }
        comboCursos = new JComboBox<>(modeloCursos);



        // --- Panel de Entradas (TOP) ---
        JPanel inputPanel = new JPanel(new GridLayout(3, 2, 5, 5));
        inputPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        inputPanel.add(new JLabel("Seleccionar Estudiante:"));
        inputPanel.add(comboEstudiantes);

        inputPanel.add(new JLabel("Seleccionar Curso:"));
        inputPanel.add(comboCursos);

        inputPanel.add(new JLabel("ID Estudiante (e.g., 101):"));
        inputPanel.add(txtEstudianteId);

        inputPanel.add(new JLabel("ID Curso (e.g., 500):"));
        inputPanel.add(txtCursoId);

        JButton btnMatricular = new JButton("Matricular Estudiante en Curso");
        btnMatricular.addActionListener(e -> enrollStudent());
        inputPanel.add(btnMatricular);
        inputPanel.add(new JLabel()); // Placeholder

        add(inputPanel, BorderLayout.NORTH);

        // --- Panel de Salida (CENTER) ---
        txtOutput.setEditable(false);
        txtOutput.setFont(new Font("Monospaced", Font.PLAIN, 12));
        JScrollPane scrollPane = new JScrollPane(txtOutput);
        scrollPane.setBorder(BorderFactory.createTitledBorder("Registro de Operaciones"));
        add(scrollPane, BorderLayout.CENTER);

        // --- Configuración final de la ventana ---
        setPreferredSize(new Dimension(800, 300));
        pack();
        setLocationRelativeTo(null);
        setVisible(true);
    }

    /**
     * Lógica de Matrícula: Orquesta las llamadas a los servicios de Spring.
     * Esta función se ejecuta en la EDT.
     */
    private void enrollStudent() {
        // Se recomienda envolver la lógica de negocio que puede ser larga en un Worker.
        // Sin embargo, para este ejemplo simple, lo ejecutamos directamente.

        // 1. Obtener entradas y validar
        int estudianteId, cursoId;
        try {
            String selectedEstudiante = (String) comboEstudiantes.getSelectedItem();
            String selectedCurso = (String) comboCursos.getSelectedItem();
            System.out.println("valor comnbo estudiante: " + selectedEstudiante);
            System.out.println("valor comnbo curso: " + selectedCurso);
            System.out.println("valor id estudiante: " + estudianteIdMap.get(selectedEstudiante));
            System.out.println("valor id curso: " + cursoIdMap.get(selectedCurso));

            estudianteId = estudianteIdMap.get(selectedEstudiante);
            cursoId = cursoIdMap.get(selectedCurso);
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Por favor, ingrese IDs numéricos válidos.", "Error de Entrada", JOptionPane.ERROR_MESSAGE);
            return;
        }

        String result;

        try {
            CursoEstudiante cursoEstudiante = estudianteCursoService.matricularCurso(estudianteId , cursoId);
            result = "ÉXITO: Estudiante Matriculado" ;
        } catch (Exception e) {
            result = "ERROR: Falló la matrícula debido a un error interno: " + e.getMessage();
        }

        // 4. Mostrar resultado
        txtOutput.append(result + "\n");
        txtOutput.setCaretPosition(txtOutput.getDocument().getLength());

        // Mostrar mensaje de éxito/error en un modal para confirmación inmediata
        if (result.startsWith("ÉXITO")) {
            JOptionPane.showMessageDialog(this, result, "Matrícula Exitosa", JOptionPane.INFORMATION_MESSAGE);
        } else {
            JOptionPane.showMessageDialog(this, result, "Error en Matrícula", JOptionPane.WARNING_MESSAGE);
        }


    }

    /**
     * Muestra la UI en la Hebra de Despacho de Eventos (EDT).
     */
    public void showFrame() {
        SwingUtilities.invokeLater(() -> setVisible(true));
    }

}
