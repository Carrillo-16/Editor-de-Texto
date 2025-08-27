package umg.edu.gt.editordetexto;

import java.util.*;

/*@author Carrillo*/
public class EditorDeTexto {

    private List<String> texto = new ArrayList<>();
    private Stack<Memento> historial = new Stack<>();

    public void escribir(String linea) {
        guardarEstado();
        texto.add(linea);
    }

    public void borrar() {
        if (!texto.isEmpty()) {
            guardarEstado();
            texto.remove(texto.size() - 1);
        }
    }

    public void deshacer() {
        if (!historial.isEmpty()) {
            Memento m = historial.pop();
            this.texto = m.getEstado();
        }
    }

    public void mostrar() {
        for (String linea : texto) {
            System.out.println(linea);
        }
    }

    public EditorIterator getIterator() {
        return new EditorIterator(texto);
    }

    public void guardarEstado() {
        historial.push(new Memento(new ArrayList<>(texto)));
    }

    public List<String> getTexto() {
        return texto;
    }
    
}



   

