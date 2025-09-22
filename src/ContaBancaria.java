public class ContaBancaria {
     private int numeroConta;
     private double saldo;
    
    
     public ContaBancaria(int numeroConta, double saldoInicial) {
        this.numeroConta = numeroConta;
        this.saldo = saldoInicial;
    }
    
    
    public void depositar(double valor) {
        if (valor > 0) {
            saldo += valor;
            System.out.println("Depósito de R$ " + valor + " realizado com sucesso!");
        } else {
            System.out.println("Valor de depósito inválido!");
        }
    }
    
    
    public void sacar(double valor) {
        if (valor > 0) {
            if (valor <= saldo) {
                saldo -= valor;
                System.out.println("Saque de R$ " + valor + " realizado com sucesso!");
            } else {
                System.out.println("Saldo insuficiente! Saldo atual: R$ " + saldo);
            }
        } else {
            System.out.println("Valor de saque inválido!");
        }
    }
    
    
    public double getSaldo() {
        return saldo;
    }
    
    
    public int getNumeroConta() {
        return numeroConta;
    }
}
