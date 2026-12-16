package produtos;

public class Produto {

    //Atributos
    String nome;
    double preco;
    int quantidade;

    //Construtor
    public Produto(String nome, double preco, int quantidade) {
        this.nome = nome;
        this.preco = preco;
        this.quantidade = quantidade;

    }

    public void adicionarEstoque(int qtd){
        if(qtd <= 0){
            System.out.println("A quantidade deve ser maior que zero.");
            return;
        }
        quantidade +=qtd;
 }

    public double calcularValorTotal(){
    return quantidade * preco;
 }

 public void exibir(){
    System.out.printf("Nome: %s\n", nome);
    System.out.printf("Preço: %.2f\n", preco);
    System.out.printf("Quantidade: %d\n", quantidade);
 }

 public void removerEstoque(int qtd){
    if(qtd <= 0){
        System.out.println("A quantidade deve ser maior que zero.");
        return;
    }
    if(qtd > quantidade){
        System.out.println("Não há estoque suficiente para remover.");
        return;
    }
    quantidade -= qtd;

 }
 }