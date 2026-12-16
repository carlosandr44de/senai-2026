// ctrl = shift + p
package produtoSobrecarga;

public class Produto {

    // atributos
    String nome;
    double preco;
    int qtd = 0;


    // Construtor 1
    public Produto(String nome, double preco) {
        this.nome = nome;
        this.preco = preco;
        this.qtd = 0;
    } 

    // Construtor 2
    public Produto(String nome, double preco, int qtdInicial) {
        this(nome, preco);
        adicionarEstoque(qtdInicial);
    }
    
    // Métodos
        // Getters
    public String getNome() {
        return nome;
    }

    public int getQtd() {
        return qtd;
    }

        // Setters
    public void setPreco(double preco) {
        if (preco <= 0) {
            System.out.println("O preço precisa ser maior que 0");
            return;
        }
    }

    public void adicionarEstoque(int qtd) {
        System.out.println("Qual quantidade desejar adicionar?");
            
            if(qtd <= 0) {
                System.out.println("Adicione pelo menos 1 quantidade para adicionar.");
                return;
            }
            else
            {
                this.qtd += qtd;
            }
    }

    public void removerEstoque(int qtd) {
        System.out.println("Qual quantidade desejar remover?");
            if (qtd <= 0) {
                System.out.println("Adicione pelo menos 1 quantidade para remover.");
                return;
            }
            if (qtd > this.qtd) {
                System.out.println("Estoque insuficiente. Disponível: " + this.qtd);
                return;
            }
            else
            {
               this.qtd -= qtd;
            }
    }

    public double calcularValorTotal() {
        return qtd * preco;
    }

    public void exibir() {
        System.out.printf("Nome: %s\n", nome);
        System.out.printf("Preço: %.2f", preco);
        System.out.printf("Quantidade: %d", qtd);
    }



   
}