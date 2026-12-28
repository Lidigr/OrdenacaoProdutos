
public class Produto implements Comparable<Produto> {

    private String nome;
    private double preco;

    // Construtor
    public Produto(String nome, double preco) {
        this.nome = nome;
        this.preco = preco;
    }

    // Getters
    public String getNome() {
        return nome;
    }

    public double getPreco() {
        return preco;
    }

    // Ordenação pelo preço: menor para maior
    @Override
    public int compareTo(Produto outro) {
        return Double.compare(this.preco, outro.preco);
    }

    // Exibição formatada do produto
    @Override
    public String toString() {
        return "Produto: " + nome +
                " | Preço: R$ " +
                String.format("%.2f", preco);
    }
}
