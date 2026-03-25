import java.util.ArrayList;

public class ContaBancaria {
    private String titular;
    private double saldo;
    private ArrayList<String> extrato;

    public ContaBancaria(String titular) {
        this.titular = titular;
        this.saldo = 0.0; // Toda conta começa zerada
        this.extrato = new ArrayList<>();
        this.extrato.add("Conta aberta com saldo R$ 0.00");
    }

    public void depositar(double valor) {
        if (valor > 0) {
            this.saldo += valor;
            extrato.add("Depósito: + R$ " + String.format("%.2f", valor));
            System.out.println(">>> Depósito realizado com sucesso!");
        } else {
            System.out.println(">>> Erro: Valor de depósito inválido.");
        }
    }

    public void sacar(double valor) {
        if (valor > 0 && valor <= this.saldo) {
            this.saldo -= valor;
            extrato.add("Saque: - R$ " + String.format("%.2f", valor));
            System.out.println(">>> Saque realizado com sucesso! Retire o dinheiro.");
        } else {
            System.out.println(">>> Erro: Saldo insuficiente ou valor inválido.");
        }
    }

    public void verExtrato() {
        System.out.println("\n--- EXTRATO BANCÁRIO ---");
        System.out.println("Titular: " + titular);
        for (String transacao : extrato) {
            System.out.println(transacao);
        }
        System.out.printf("SALDO ATUAL: R$ %.2f\n", saldo);
        System.out.println("------------------------");
    }

    public double getSaldo() {
        return saldo;
    }
}