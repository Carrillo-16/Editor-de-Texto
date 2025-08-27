package umg.edu.gt.editordetexto;

import java.util.Iterator;
import java.util.List;

public class EditorIterator implements Iterator<String> {
    private List<String> lineas;
    private int posicion = 0;

    public EditorIterator(List<String> lineas) {
        this.lineas = lineas;
    }

    public boolean hasNext() {
        return posicion < lineas.size();
    }

    public String next() {
        return lineas.get(posicion++);
    }
}

