package crud;

import javax.swing.SwingUtilities;

public class Principal {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            GestorContactos gestor = new GestorContactos("friendsContact.txt");
            VentanaCRUD ventana = new VentanaCRUD(gestor);
            ventana.setVisible(true);
        });
    }
}