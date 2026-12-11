package estruturas_repetitivas;

import java.util.Locale;
import java.util.Scanner;

public class TerminalBancarioInterativo {

	public static void main(String[] args) {

		Locale.setDefault(Locale.US);

		Scanner sc = new Scanner(System.in);

		double saldo = 1000.00;
		boolean houveSaque = false;
		int cont = 0;

		System.out.println("Menu de Opções:");
		System.out.println();

		System.out.println("1) Consultar Saldo");
		System.out.println("2) Depositar");
		System.out.println("3) Sacar");
		System.out.println("4) Sair");

		System.out.print("Digite a opção: ");
		int opcao = sc.nextInt();

		while (opcao != 4) {

			switch (opcao) {

			case 1:
				System.out.printf("Seu saldo é R$ %.2f %n", saldo);
				break;
			case 2:
				System.out.print("Digite o valor do deposito: R$ ");
				double deposito = sc.nextDouble();

				while (deposito <= 0.0) {
					System.out.print("Valor abaixo ou igual 0, digite um valor acima de zero: R$ ");
					deposito = sc.nextDouble();
				}
				saldo = saldo + deposito;
				cont++;
				System.out.println("Deposito concluido!"); 
				break;
			case 3:
				System.out.print("Digite o valor do saque: R$ ");
				double saque = sc.nextDouble();

				while (saque <= 0.0) {
					System.out.println("Valor abaixo ou igual a 0, digite um valor acima de zero: R$ ");
					saque = sc.nextDouble();
				}

				if (saque > saldo) {
					System.out.println("Saldo insuficiente!");
				} else {
					saldo = saldo - saque;
					houveSaque = true;
					cont++;
					System.out.println("Saque concluido!"); 
				}
				break;
			default:
				System.out.println("Opção invalida!");
				break;
			}

			System.out.print("Digite a opção: ");
			opcao = sc.nextInt();

		}

		System.out.printf("Seu saldo final é R$ %.2f %n", saldo);
		System.out.println("Quantidade de operações concluidas: " + cont);

		if (houveSaque) {
			System.out.println("Houve retirada de dinheiro");
		}

		else {
			System.out.println("Não houve retirada de dinheiro");
		}

		sc.close();
	}

}
