package umg.edu.gt.editordetexto;

public class BorrarCommand implements Command {
    private EditorDeTexto editor;

    public BorrarCommand(EditorDeTexto editor) {
        this.editor = editor;
    }

    public void execute() {
        editor.borrar();
    }
}

