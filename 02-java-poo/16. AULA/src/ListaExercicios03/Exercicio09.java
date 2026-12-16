package ListaExercicios03;

public class Exercicio09 {
    public static void main(String[] args) {
        ContaBancaria[] contas = {
            new ContaBancaria("José Almeida", 101, 10011, 500.0),
            new ContaBancaria("Francisca Lima", 201, 10022, 1200.0),
            new ContaBancaria("Raimundo Costa", 102, 20011, 300.0),
            new ContaBancaria("Valéria Nunes", 301, 30011, 150.0)
        };

        // Deposita 100.0 apenas nas contas com saldo estritamente menor que 500.0
        for (ContaBancaria conta : contas) {
            if (conta.getSaldo() < 500.0) {
                conta.depositar(100.0);
            }
        }

        // Exibe titular e saldo de todas as contas
        for (ContaBancaria conta : contas) {
            System.out.println(conta.getTitular() + " | " + conta.getSaldo());
        }
    }
}