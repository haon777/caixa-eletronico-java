import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner leitorText = new Scanner(System.in);
        Scanner leitorNum = new Scanner(System.in);
        
        System.out.println("--- BEM-VINDO AO BANCO ---");
        System.out.print("Digite o nome do titular para abrir a conta: ");
        String nome = leitorText.nextLine();
        
        ContaBancaria conta = new ContaBancaria(nome);
        int opcao = 0;

        while (opcao != 4) {
            System.out.println("\n--- CAIXA ELETRÔNICO ---");
            System.out.println("1 - Depositar");
            System.out.println("2 - Sacar");
            System.out.println("3 - Ver Extrato");
            System.out.println("4 - Sair");
            System.out.print("Escolha: ");
            opcao = leitorNum.nextInt();

            if (opcao == 1) {
                System.out.print("Valor do depósito: R$ ");
                double valor = leitorNum.nextDouble();
                conta.depositar(valor);

            } else if (opcao == 2) {
                System.out.print("Valor do saque: R$ ");
                double valor = leitorNum.nextDouble();
                conta.sacar(valor);

            } else if (opcao == 3) {
                conta.verExtrato();
                
            } else if (opcao != 4) {
                System.out.println("Opção inválida.");
            }
        }
        System.out.println("Obrigado por utilizar nossos serviços!");
    }
}