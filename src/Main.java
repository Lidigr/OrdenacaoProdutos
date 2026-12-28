
import java.util.ArrayList;
import java.util.List;

public class Main {

    public static void main(String[] args) {

        // Criando a lista de produtos
        List<Produto> produtos = new ArrayList<>();

        // Adicionando produtos
        produtos.add(new Produto("Notebook", 3500.00));
        produtos.add(new Produto("Mouse", 80.00));
        produtos.add(new Produto("Teclado", 150.00));
        produtos.add(new Produto("Monitor", 1200.00));
        produtos.add(new Produto("Headset", 250.00));

        // Exibindo os produtos ordenados
        System.out.println("PRODUTOS ORDENADOS POR PREÇO:");
        System.out.println("--------------------------------");

        ListaUtil.ordenarExibir(produtos);
    }
}

