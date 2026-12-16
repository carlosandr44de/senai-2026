package contaBancaria;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) throws Exception {
        
        ContaBancaria conta1 = new ContaBancaria("Carla Gomez", 101, 10011);
        Scanner sc = new Scanner(System.in);

        System.err.println(conta1.getSaldo());;

        
        conta1.depositar(sc, 500);
        conta1.sacar(sc, 200);
        System.out.println(conta1.getSaldo());
        conta1.setTitular("Carla Gomez Souza");

        System.out.println(conta1.getTitular());
        System.out.println(conta1.getNumeroAgencia());
        System.out.println(conta1.getNumeroConta());
        System.out.println(conta1.getSaldo());
    }
}
