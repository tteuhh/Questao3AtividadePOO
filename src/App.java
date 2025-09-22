public class App {
    public static void main(String[] args) throws Exception {
         ContaBancaria conta = new ContaBancaria(12345, 1000.00);
        
        System.out.println("=== CONTA BANCÁRIA ===");
        System.out.println("Número da conta: " + conta.getNumeroConta());
        System.out.println("Saldo inicial: R$ " + conta.getSaldo());
        System.out.println();
        
        
        conta.depositar(500.00);
        System.out.println("Saldo após depósito: R$ " + conta.getSaldo());
        System.out.println();
        
        conta.sacar(300.00);
        System.out.println("Saldo após saque: R$ " + conta.getSaldo());
        System.out.println();
    }
}
