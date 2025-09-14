import java.util.ArrayList;
import java.util.List;

public class ArbolNumeros {
    NodoNumero raiz;

    public ArbolNumeros() {
        raiz = null;
    }

    // Insertar un número en el árbol
    public void insertar(int valor) {
        raiz = insertarRecursivo(raiz, valor);
    }

    private NodoNumero insertarRecursivo(NodoNumero nodo, int valor) {
        if (nodo == null) {
            return new NodoNumero(valor);
        }
        if (valor < nodo.valor) {
            nodo.izquierda = insertarRecursivo(nodo.izquierda, valor);
        } else if (valor > nodo.valor) {
            nodo.derecha = insertarRecursivo(nodo.derecha, valor);
        }
        return nodo;
    }

    // Recorrido de mayor a menor (Derecha -> Raíz -> Izquierda)
    public List<Integer> obtenerMayorAMenor() {
        List<Integer> lista = new ArrayList<>();
        recorrerDescendente(raiz, lista);
        return lista;
    }

    private void recorrerDescendente(NodoNumero nodo, List<Integer> lista) {
        if (nodo != null) {
            recorrerDescendente(nodo.derecha, lista);
            lista.add(nodo.valor);
            recorrerDescendente(nodo.izquierda, lista);
        }
    }
}
