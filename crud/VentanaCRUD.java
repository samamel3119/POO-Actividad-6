package crud;

import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.GridLayout;
import java.util.List;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.JTextField;

public class VentanaCRUD extends JFrame {

    private final GestorContactos gestor;
    private final JTextField campoNombre;
    private final JTextField campoNumero;
    private final JTextArea areaResultados;
    private final JButton btnCreate;
    private final JButton btnRead;
    private final JButton btnUpdate;
    private final JButton btnDelete;

    public VentanaCRUD(GestorContactos gestor) {
        this.gestor = gestor;

        setTitle("Gestión de Contactos - CRUD (Archivo de Texto)");
        setSize(520, 420);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(10, 10));

        JPanel panelFormulario = new JPanel(new GridLayout(2, 2, 8, 8));
        panelFormulario.setBorder(BorderFactory.createEmptyBorder(10, 10, 0, 10));

        panelFormulario.add(new JLabel("Nombre:"));
        campoNombre = new JTextField();
        panelFormulario.add(campoNombre);

        panelFormulario.add(new JLabel("Número:"));
        campoNumero = new JTextField();
        panelFormulario.add(campoNumero);

        add(panelFormulario, BorderLayout.NORTH);

        areaResultados = new JTextArea();
        areaResultados.setEditable(false);
        JScrollPane scrollPane = new JScrollPane(areaResultados);
        scrollPane.setBorder(BorderFactory.createTitledBorder("Registros en friendsContact.txt"));
        add(scrollPane, BorderLayout.CENTER);

        JPanel panelBotones = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 10));
        btnCreate = new JButton("Create");
        btnRead = new JButton("Read");
        btnUpdate = new JButton("Update");
        btnDelete = new JButton("Delete");

        panelBotones.add(btnCreate);
        panelBotones.add(btnRead);
        panelBotones.add(btnUpdate);
        panelBotones.add(btnDelete);

        add(panelBotones, BorderLayout.SOUTH);

        configurarEventos();
        refrescarLista("");
    }

    private void configurarEventos() {
        btnCreate.addActionListener(e -> {
            String nombre = campoNombre.getText().trim();
            String numero = campoNumero.getText().trim();

            if (nombre.isEmpty() || numero.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Ingresa nombre y número para crear.");
                return;
            }

            String mensaje = gestor.crearContacto(nombre, numero);
            JOptionPane.showMessageDialog(this, mensaje);
            limpiarCampos();
            refrescarLista("");
        });

        btnRead.addActionListener(e -> {
            String filtro = campoNombre.getText().trim();
            refrescarLista(filtro);
        });

        btnUpdate.addActionListener(e -> {
            String nombre = campoNombre.getText().trim();
            String nuevoNumero = campoNumero.getText().trim();

            if (nombre.isEmpty() || nuevoNumero.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Ingresa el nombre a actualizar y el nuevo número.");
                return;
            }

            String mensaje = gestor.actualizarContacto(nombre, nuevoNumero);
            JOptionPane.showMessageDialog(this, mensaje);
            limpiarCampos();
            refrescarLista("");
        });

        btnDelete.addActionListener(e -> {
            String nombre = campoNombre.getText().trim();

            if (nombre.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Ingresa el nombre del contacto a eliminar.");
                return;
            }

            String mensaje = gestor.eliminarContacto(nombre);
            JOptionPane.showMessageDialog(this, mensaje);
            limpiarCampos();
            refrescarLista("");
        });
    }

    private void refrescarLista(String filtro) {
        List<String> contactos = gestor.leerContactos(filtro);
        areaResultados.setText("");
        if (contactos.isEmpty()) {
            areaResultados.setText("No hay registros para mostrar.");
            return;
        }
        for (String c : contactos) {
            areaResultados.append(c + "\n");
        }
    }

    private void limpiarCampos() {
        campoNombre.setText("");
        campoNumero.setText("");
    }
}
