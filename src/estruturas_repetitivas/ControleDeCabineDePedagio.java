package estruturas_repetitivas;

import java.util.Scanner;

import java.util.Locale;

public class ControleDeCabineDePedagio {
	
	public static void main(String[] args) {
	
	Locale.setDefault(Locale.US);

	Scanner sc = new Scanner(System.in);

	System.out.println("1 -> Moto (R$ 4.50)");
	System.out.println("2 -> Carro de passeio (R$ 9.00)");
	System.out.println("3 -> Caminhão (R$ 18.00)");
	System.out.println();

	System.out.print("Digite o codigo do veiculo: ");
	int codigo = sc.nextInt();

	int cont = 0;
	double moto = 0.0;
	double carro = 0.0;
	double caminhao = 0.0;

	while (codigo != 0) {
		switch (codigo) {

		case 1:
			moto = moto + 4.50;
			break;
		case 2:
			carro = carro + 9.00;
			break;
		case 3:
			caminhao = caminhao + 18.00;
			break;
		default:
			System.out.println("Codigo invalido! Tente novamente.");
			break;
		}

		if (codigo <= 3 && codigo > 0) {
			cont++;
		}

		System.out.print("Digite o codigo do veiculo: ");
		codigo = sc.nextInt();

	}

	if (cont == 0) {
		System.out.println("Nenhum veiculo registrado no turno.");
	}

	else {
		System.out.println("O total de veiculos foram de: " + cont);

		double total = moto + carro + caminhao;

		System.out.printf("O faturamento total foi de: R$ %.2f %n", total);

		double ticket = total / cont;

		System.out.printf("O Ticket medio por cada veiculo foi de: R$ %.2f %n", ticket);
	}

	sc.close();
}

}


