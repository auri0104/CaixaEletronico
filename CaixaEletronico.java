package fag;
import java.util.Scanner;

public class CaixaEletronico {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

       
   double saldo = 0.0; 
   int opcao = 0;
   double limite_dia = 500.0; 
   double sacadoHoje = 0.0; 

   int senha_certa = 1234; 
   int tentativas = 0;
   boolean acessoPermitido = false;

       while (tentativas < 3) {
        System.out.print("Digite sua senha: ");
        int senha = scanner.nextInt();
          if (senha == senha_certa) {
                acessoPermitido = true;
                break; 
            } else {
                tentativas++;
                System.out.println("Senha incorreta. Tentativa " + tentativas);
            }
        }

        if (!acessoPermitido) {
            System.out.println("Acesso bloqueado.");
            scanner.close();
            return; 
        }

        while (opcao != 4) {
         System.out.println("\nCaixa Eletrônico");
         System.out.println("\n1. Consultar saldo");
         System.out.println("\n2. Depositar dinheiro");
         System.out.println("\n3. Sacar dinheiro");
         System.out.println("\n4. Sair");
         System.out.print("Escolha uma opção: ");

         opcao = scanner.nextInt();
         switch (opcao) {
                case 1:
                    System.out.println("Seu saldo é: R$ " + String.format("%.2f", saldo));
                    break;

                case 2:
                    System.out.print("Digite o valor para depósito: ");
                    double deposito = scanner.nextDouble();
                    if (deposito > 0) {
                        saldo += deposito;
                        System.out.println("Depósito de R$ " + String.format("%.2f", deposito) + " realizado com sucesso!");
                    } else {
                        System.out.println("Valor inválido. Digite um valor maior que zero.");
                    }
                    break;

                case 3:
                    System.out.print("Digite o valor para saque: ");
                    double saque = scanner.nextDouble();

                    if (saque <= 0) {
                        System.out.println("Valor inválido. Digite um valor maior que zero.");
                    } else if (saque > saldo) {
                        System.out.println("Saldo insuficiente.");
                    } else if (sacadoHoje + saque > limite_dia) {
                        System.out.println("Limite diário de R$ " + String.format("%.2f", limite_dia) + " atingido.");
                    } else {
                        saldo -= saque;
                        sacadoHoje += saque;
                        System.out.println("Saque de R$ " + String.format("%.2f", saque) + " realizado com sucesso!");
                    }
                    break;

                case 4:
                    System.out.println("Saindo...");
                    break;

                default:
                    System.out.println("Opção inválida!");
            }
        }

        scanner.close();
    }
}