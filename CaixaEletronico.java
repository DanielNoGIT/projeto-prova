import java.util.Scanner;

public class CaixaEletronico {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        ContaBancaria minhaConta = new ContaBancaria("Daniel ", 500.00);

        while (true) {
            System.out.println("\n--- BEM-VINDO AO CAIXA ELETRÔNICO ---");
            System.out.println("Titular: " + minhaConta.getTitular());
            System.out.println("1. Consultar Saldo");
            System.out.println("2. Depositar");
            System.out.println("3. Sacar");
            System.out.println("4. Sair");
            System.out.print("Escolha uma opção: ");

            int opcao = scanner.nextInt();

            switch (opcao) {
                case 1:
                System.out.println("Seu saldo atual é: R$" + minhaConta.getSaldo());
                    break;
                case 2:
                double valorDeposito = scanner.nextDouble();
                    minhaConta.depositar(valorDeposito);
                    break;
                case 3:
                 System.out.print("Digite o valor para saque: ");
                    double valorSaque = scanner.nextDouble();
                    minhaConta.sacar(valorSaque); 
                    break;
                case 4:
                System.out.println("Obrigado por utilizar nosso caixa eletrônico. Até logo!");
                    scanner.close(); 
                    return; 
                default:
                    System.out.println("Opção inválida. Tente novamente.");
                    break;
            }
    }  
} 
}
