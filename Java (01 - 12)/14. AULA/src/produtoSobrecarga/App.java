package produtoSobrecarga;

public class App {
    public static void main(String[] args) throws Exception {
        
        Produto p1 = new Produto("Halfcab Vans", 249.90, 10);
        Produto p2 = new Produto("Roda Moska", 101.90, 1);


        System.out.printf("%s: R$ %.2f%n", p1.nome, p1.calcularValorTotal());
        System.out.printf("%s: R$ %.2f%n", p2.nome, p2.calcularValorTotal());
    }
}
