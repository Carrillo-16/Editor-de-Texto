package umg.edu.gt.editordetexto;

import java.io.FileWriter;
import java.io.IOException;
import java.util.List;

public class GuardadoTexto extends GuardarArchivo {

    protected void validarTexto(List<String> texto) {
        if (texto.isEmpty()) {
            System.out.println("El texto está vacío. No se puede guardar.");
        }
    }

    protected String formatearTexto(List<String> texto) {
        return String.join("\n", texto);
    }

    protected void escribirArchivo(String contenido) {
        try (FileWriter writer = new FileWriter("texto_guardado.txt")) {
            writer.write(contenido);
            System.out.println("Archivo guardado exitosamente.");
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}

