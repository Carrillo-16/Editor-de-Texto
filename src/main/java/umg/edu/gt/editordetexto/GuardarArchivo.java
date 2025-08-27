package umg.edu.gt.editordetexto;

import java.util.List;

public abstract class GuardarArchivo {
    public final void guardar(List<String> texto) {
        validarTexto(texto);
        String contenido = formatearTexto(texto);
        escribirArchivo(contenido);
    }

    protected abstract void validarTexto(List<String> texto);
    protected abstract String formatearTexto(List<String> texto);
    protected abstract void escribirArchivo(String contenido);
}
