import java.util.HashSet;
import java.util.Set;
import java.util.TreeSet;

public class CadastroProdutos {
    //Atributos
    private Set<Produto> produtoSet;

    public CadastroProdutos() {
        this.produtoSet = new HashSet<>();
    }

    public void adicionarProduto(long cod, String nome, double preco, int quantidade) {
        produtoSet.add(new Produto(cod, nome, preco, quantidade));
    }

    public Set<Produto> exibirProdsutosPorNome() {
        Set<Produto> produtosPorNome = new TreeSet<>(produtoSet);
        return produtosPorNome;
    }

    public Set<Produto> exibirProdutosPorPreco() {
        Set<Produto> produtosPorPreco = new TreeSet<>(new ComparatorPorPreco());
        produtosPorPreco.addAll(produtoSet);
        return produtosPorPreco;
    }

    public boolean removerProduto(long codigo) {
        return produtoSet.removeIf(p -> p.getCodigo() == codigo);
    }

    public Set<Produto> exibirProduto() {
        return produtoSet;
    }

    public boolean atualizarProduto(long codigo, String novoNome, double novoPreco, int novaQuantidade) {
        for (Produto p : produtoSet) {
            if (p.getCodigo() == codigo) {
                p.setNome(novoNome);
                p.setPreco(novoPreco);
                p.setQuantidade(novaQuantidade);
                return true;
            }
        }
        return false;
    }
    public static void main(String[] args) {

        CadastroProdutos cadastro = new CadastroProdutos();

        cadastro.adicionarProduto(1, "Teclado", 150.0, 10);
        cadastro.adicionarProduto(2, "Mouse", 80.0, 20);
        cadastro.adicionarProduto(3, "Monitor", 900.0, 5);

        System.out.println("=== Produtos ===");
        System.out.println(cadastro.exibirProduto());

        System.out.println("\n=== Ordenados por Nome ===");
        System.out.println(cadastro.exibirProdsutosPorNome());

        System.out.println("\n=== Ordenados por Preço ===");
        System.out.println(cadastro.exibirProdutosPorPreco());

        cadastro.atualizarProduto(2, "Mouse Gamer", 120.0, 15);
        System.out.println("\n=== Após Atualização ===");
        System.out.println(cadastro.exibirProduto());

        cadastro.removerProduto(1);
        System.out.println("\n=== Após Remoção ===");
        System.out.println(cadastro.exibirProduto());
    }
}