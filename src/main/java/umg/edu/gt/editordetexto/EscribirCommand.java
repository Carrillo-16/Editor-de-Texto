package umg.edu.gt.editordetexto;

public class EscribirCommand implements Command {
    private EditorDeTexto editor;
    private String linea;

    public EscribirCommand(EditorDeTexto editor, String linea) {
        this.editor = editor;
        this.linea = linea;
    }

    public void execute() {
        editor.escribir(linea);
    }
}

