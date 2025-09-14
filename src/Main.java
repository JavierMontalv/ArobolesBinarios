//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
import java.io.*;
import java.util.*;

public class Main {
    public static void main(String[] args) {
        // ==============================
        // PARTE 1: ÁRBOL DE NÚMEROS
        // ==============================
        System.out.println("=== PARTE 1: Números de mayor a menor ===");

        ArbolNumeros arbolNum = new ArbolNumeros();
        // Agrega los números que quieras (definidos por el estudiante)
        int[] numeros = {10, 4, 15, 2, 8, 12, 20};
        for (int num : numeros) {
            arbolNum.insertar(num);
        }

        // Mostrar de mayor a menor
        List<Integer> numerosDesc = arbolNum.obtenerMayorAMenor();
        System.out.println("Números ordenados de mayor a menor:");
        for (int n : numerosDesc) {
            System.out.print(n + " ");
        }
        System.out.println("\n");

        // ==============================
        // PARTE 2: ÁRBOL DE PALABRAS
        // ==============================
        System.out.println("=== PARTE 2: Palabras por frecuencia ===");

        ArbolPalabras arbol = new ArbolPalabras();

        try (BufferedReader br = new BufferedReader(new FileReader("src/frase.txt"))) {
            String linea;
            while ((linea = br.readLine()) != null) {
                String[] palabras = linea.toLowerCase().split("\\W+");
                for (String p : palabras) {
                    if (!p.isEmpty()) {
                        arbol.insertar(p);
                    }
                }
            }
        } catch (IOException e) {
            System.err.println("Error leyendo archivo 'frase.txt': " + e.getMessage());
            return;
        }

        // Obtener lista de palabras
        List<NodoPalabra> lista = arbol.obtenerListaPalabras();

        // Ordenar por frecuencia descendente y luego alfabético
        lista.sort((a, b) -> {
            int cmp = Integer.compare(b.frecuencia, a.frecuencia);
            return (cmp != 0) ? cmp : a.palabra.compareTo(b.palabra);
        });

        // Mostrar resultado
        System.out.println("Palabras ordenadas por frecuencia:");
        for (NodoPalabra nodo : lista) {
            System.out.printf("%s -> %d veces%n", nodo.palabra, nodo.frecuencia);
        }
    }
}
