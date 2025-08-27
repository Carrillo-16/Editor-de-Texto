package umg.edu.gt.editordetexto;

public class DeshacerCommand implements Command {
    private EditorDeTexto editor;

    public DeshacerCommand(EditorDeTexto editor) {
        this.editor = editor;
    }

    public void execute() {
        editor.deshacer();
    }
}
