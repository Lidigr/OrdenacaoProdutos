
import java.util.Collections;
import java.util.List;

public class ListaUtil {

    // Metodo genérico para ordenar e exibir listas
    public static <T extends Comparable<T>> void ordenarExibir(List<T> lista) {

        // Ordena a lista
        Collections.sort(lista);

        // Exibe os elementos
        for (T item : lista) {
            System.out.println(item);
        }
    }
}

