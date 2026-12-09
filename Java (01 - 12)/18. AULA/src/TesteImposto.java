public class TesteImposto {
    public static void main(String[] args) throws Exception {
        
        PessoaFisica pf = new PessoaFisica("Carlos", 4000.00, "123-456-789.10");
        PessoaJuridica pj = new PessoaJuridica("Padaria", 80000.00, "123456789/89");

        System.out.println("pf");
        System.out.printf("Imposto a pagar: %.2f%n", pf.calcularImposto());
        System.out.println("pj");
        System.out.printf("Imposto a pagar: %.2f%n", pj.calcularImposto());
    }
}
