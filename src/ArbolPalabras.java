import java.util.ArrayList;
import java.util.List;

public class ArbolPalabras {
    private NodoPalabra raiz;

    public ArbolPalabras() {
        raiz = null;
    }

    // Inserta palabra (si existe, incrementa frecuencia)
    public void insertar(String palabra) {
        raiz = insertarRec(raiz, palabra);
    }

    private NodoPalabra insertarRec(NodoPalabra nodo, String palabra) {
        if (nodo == null) {
            return new NodoPalabra(palabra);
        }
        int cmp = palabra.compareTo(nodo.palabra);
        if (cmp < 0) {
            nodo.izquierda = insertarRec(nodo.izquierda, palabra);
        } else if (cmp > 0) {
            nodo.derecha = insertarRec(nodo.derecha, palabra);
        } else {
            nodo.frecuencia++; // palabra repetida
        }
        return nodo;
    }

    // Recorre el árbol InOrden y agrega nodos a la lista
    private void inOrden(NodoPalabra nodo, List<NodoPalabra> lista) {
        if (nodo == null) return;
        inOrden(nodo.izquierda, lista);
        lista.add(nodo);
        inOrden(nodo.derecha, lista);
    }

    // Devuelve lista de nodos (palabra + frecuencia) en orden lexicográfico
    public List<NodoPalabra> obtenerListaPalabras() {
        List<NodoPalabra> lista = new ArrayList<>();
        inOrden(raiz, lista);
        return lista;
    }
}
