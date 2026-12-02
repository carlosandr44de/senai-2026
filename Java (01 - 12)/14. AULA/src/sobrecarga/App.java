package sobrecarga;

public class App {

    public static void main(String[] args) {
        Pessoa pessoa1 = new Pessoa("Marina");
        Pessoa pessoa2 = new Pessoa("Marina", 25);
        Pessoa pessoa3 = new Pessoa("Marina", 25, "marina@teste.com");

        pessoa1.exibir();
        pessoa2.exibir();
        pessoa3.exibir();
    }

    static void apresentar(String nome) {
        System.out.println("Boa noite, eu sou " + nome + "!");
    }

    static void apresentar(String nome, int idade, String email) {
        System.out.println("Olá, meu nome é " + nome + "." + "Tenho " + idade + " anos.");
        System.out.println("Meu email para contato é " + email + ".");
    }
}
