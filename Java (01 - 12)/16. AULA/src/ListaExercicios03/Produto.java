package ListaExercicios03;

public class Produto {

    // Atributos privados (encapsulamento)
    private String nome;
    private double preco;
    private int qtd;

    // Construtor: inicializa os atributos ao criar o Produto
    public Produto(String nome, double preco, int qtd) {
        this.nome = nome;
        this.preco = preco;
        this.qtd = qtd;
    }

    // Getters: retornam os valores dos atributos privados
    public String getNome() {
        return nome;
    }

    public double getPreco() {
        return preco;
    }

    public int getQtd() {
        return qtd;
    }

    // Adiciona unidades ao estoque atual se a quantidade for válida
    public void adicionarEstoque(int qtd) {
        if (qtd <= 0) {
            System.out.println("Quantidade inválida.");
            return;
        }
        this.qtd += qtd;
    }

    // Remove unidades do estoque atual se houver saldo suficiente e qtd > 0
    public void removerEstoque(int qtd) {
        if (qtd <= 0 || qtd > this.qtd) {
            System.out.println("Quantidade inválida.");
            return;
        }
        this.qtd -= qtd;
    }

    // Calcula e retorna o valor total em estoque do produto
    public double calcularValorTotal() {
        return this.preco * this.qtd;
    }

    // Exibe os dados do produto e o valor total em estoque
    public void exibir() {
        System.out.println("Nome: " + this.nome
                + " | Preço: " + this.preco
                + " | Quantidade: " + this.qtd
                + " | Valor total: " + calcularValorTotal());
    }
}