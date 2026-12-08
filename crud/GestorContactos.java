package crud;

import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.util.ArrayList;
import java.util.List;

public class GestorContactos {

    private final File archivo;

    public GestorContactos(String rutaArchivo) {
        this.archivo = new File(rutaArchivo);
    }
    public String crearContacto(String nombre, String numero) {
        try {
            if (!archivo.exists()) {
                archivo.createNewFile();
            }

            try (RandomAccessFile raf = new RandomAccessFile(archivo, "rw")) {
                long numeroLong = Long.parseLong(numero.trim());

                while (raf.getFilePointer() < raf.length()) {
                    String linea = raf.readLine();
                    if (linea == null || linea.isBlank()) continue;

                    String[] partes = linea.split("!");
                    String nombreExistente = partes[0];
                    long numeroExistente = (partes.length > 1) ? Long.parseLong(partes[1]) : 0;

                    if (nombreExistente.equalsIgnoreCase(nombre.trim()) || numeroExistente == numeroLong) {
                        return "Ya existe un contacto con ese nombre o número.";
                    }
                }

                raf.writeBytes(nombre.trim() + "!" + numeroLong);
                raf.writeBytes(System.lineSeparator());
                return "Contacto creado correctamente.";
            }
        } catch (NumberFormatException e) {
            return "El número debe ser un valor numérico válido.";
        } catch (IOException e) {
            return "Error al guardar el contacto: " + e.getMessage();
        }
    }

    public List<String> leerContactos(String filtroNombre) {
        List<String> resultados = new ArrayList<>();
        if (!archivo.exists()) {
            return resultados;
        }

        try (RandomAccessFile raf = new RandomAccessFile(archivo, "r")) {
            while (raf.getFilePointer() < raf.length()) {
                String linea = raf.readLine();
                if (linea == null || linea.isBlank()) continue;

                String[] partes = linea.split("!");
                String nombre = partes[0];
                String numero = (partes.length > 1) ? partes[1] : "";

                if (filtroNombre == null || filtroNombre.isBlank()
                        || nombre.toLowerCase().contains(filtroNombre.trim().toLowerCase())) {
                    resultados.add("Nombre: " + nombre + " | Número: " + numero);
                }
            }
        } catch (IOException e) {
            resultados.add("Error al leer el archivo: " + e.getMessage());
        }
        return resultados;
    }

    public String actualizarContacto(String nombreObjetivo, String nuevoNumero) {
        if (!archivo.exists()) {
            return "El archivo de contactos no existe.";
        }

        File archivoTemporal = new File(archivo.getParentFile() == null ? "." : archivo.getParent(),
                "temp_" + archivo.getName());
        boolean encontrado = false;

        try {
            long nuevoNumLong = Long.parseLong(nuevoNumero.trim());

            try (RandomAccessFile raf = new RandomAccessFile(archivo, "rw");
                 RandomAccessFile tmpRaf = new RandomAccessFile(archivoTemporal, "rw")) {

                while (raf.getFilePointer() < raf.length()) {
                    String linea = raf.readLine();
                    if (linea == null || linea.isBlank()) continue;

                    String[] partes = linea.split("!");
                    String nombre = partes[0];

                    if (nombre.equalsIgnoreCase(nombreObjetivo.trim())) {
                        encontrado = true;
                        linea = nombre + "!" + nuevoNumLong;
                    }

                    tmpRaf.writeBytes(linea);
                    tmpRaf.writeBytes(System.lineSeparator());
                }
            }

            if (!encontrado) {
                archivoTemporal.delete();
                return "No se encontró el contacto para actualizar.";
            }

            try (RandomAccessFile raf = new RandomAccessFile(archivo, "rw");
                 RandomAccessFile tmpRaf = new RandomAccessFile(archivoTemporal, "r")) {
                raf.setLength(0);
                while (tmpRaf.getFilePointer() < tmpRaf.length()) {
                    raf.writeBytes(tmpRaf.readLine());
                    raf.writeBytes(System.lineSeparator());
                }
            }
            archivoTemporal.delete();
            return "Contacto actualizado correctamente.";

        } catch (NumberFormatException e) {
            archivoTemporal.delete();
            return "El nuevo número debe ser numérico.";
        } catch (IOException e) {
            archivoTemporal.delete();
            return "Error al actualizar: " + e.getMessage();
        }
    }

    public String eliminarContacto(String nombreObjetivo) {
        if (!archivo.exists()) {
            return "El archivo de contactos no existe.";
        }

        File archivoTemporal = new File(archivo.getParentFile() == null ? "." : archivo.getParent(),
                "temp_" + archivo.getName());
        boolean eliminado = false;

        try {
            try (RandomAccessFile raf = new RandomAccessFile(archivo, "rw");
                 RandomAccessFile tmpRaf = new RandomAccessFile(archivoTemporal, "rw")) {

                while (raf.getFilePointer() < raf.length()) {
                    String linea = raf.readLine();
                    if (linea == null || linea.isBlank()) continue;

                    String[] partes = linea.split("!");
                    String nombre = partes[0];

                    if (nombre.equalsIgnoreCase(nombreObjetivo.trim())) {
                        eliminado = true;
                        continue;
                    }

                    tmpRaf.writeBytes(linea);
                    tmpRaf.writeBytes(System.lineSeparator());
                }
            }

            if (!eliminado) {
                archivoTemporal.delete();
                return "No se encontró el contacto para eliminar.";
            }

            try (RandomAccessFile raf = new RandomAccessFile(archivo, "rw");
                 RandomAccessFile tmpRaf = new RandomAccessFile(archivoTemporal, "r")) {
                raf.setLength(0);
                while (tmpRaf.getFilePointer() < tmpRaf.length()) {
                    raf.writeBytes(tmpRaf.readLine());
                    raf.writeBytes(System.lineSeparator());
                }
            }
            archivoTemporal.delete();
            return "Contacto eliminado correctamente.";

        } catch (IOException e) {
            archivoTemporal.delete();
            return "Error al eliminar: " + e.getMessage();
        }
    }
}