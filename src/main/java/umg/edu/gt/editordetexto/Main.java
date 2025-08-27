package umg.edu.gt.editordetexto;

public class Main {
    public static void main(String[] args) {
        EditorDeTexto editor = new EditorDeTexto();

        Command escribir1 = new EscribirCommand(editor, "Hola, este es un editor.");
        Command escribir2 = new EscribirCommand(editor, "Escribiendo una segunda línea.");
        Command borrar = new BorrarCommand(editor);
        Command deshacer = new DeshacerCommand(editor);

        escribir1.execute();
        escribir2.execute();
        editor.mostrar();

        borrar.execute();
        System.out.println("\nDespués de borrar:");
        editor.mostrar();

        deshacer.execute();
        System.out.println("\nDespués de deshacer:");
        editor.mostrar();

        // Usar Iterator
        System.out.println("\nUsando Iterator:");
        EditorIterator it = editor.getIterator();
        while (it.hasNext()) {
            System.out.println("> " + it.next());
        }

        // Guardar usando Template Method
        GuardarArchivo guardador = new GuardadoTexto();
        guardador.guardar(editor.getTexto());
    }
}
