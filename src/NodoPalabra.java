public class NodoPalabra {
    String palabra;
    int frecuencia;
    NodoPalabra izquierda, derecha;

    public NodoPalabra(String palabra) {
        this.palabra = palabra;
        this.frecuencia = 1;
        this.izquierda = null;
        this.derecha = null;
    }
}
