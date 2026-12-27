package trilha;

	import java.util.Scanner;

	public class trilha5 {
		static Scanner sc = new Scanner(System.in);

		public static void main(String[] args) {

			ex1();
		}

		public static void ex1() {

			int pequeno, medio, grande, desconto;
			double total;

			System.out.print("Quantidade de açaí pequeno: ");
			pequeno = sc.nextInt();

			System.out.print("Quantidade de açaí médio: ");
			medio = sc.nextInt();

			System.out.print("Quantidade de açaí grande: ");
			grande = sc.nextInt();

			System.out.print("Percentual de desconto: ");
			desconto = sc.nextInt();

			total = (pequeno * 13.50) + (medio * 15.00) + (grande * 17.50);

			total = total - (total * desconto / 100);

			System.out.println("Seu pedido foi registrado.");
			System.out.println("Açaí P: " + pequeno);
			System.out.println("Açaí M: " + medio);
			System.out.println("Açaí G: " + grande);

			System.out.println("Desconto de " + desconto + "% aplicado.");
			System.out.printf("Total R$ %.2f%n", total);

		}

		public static void ex2() {

			Scanner sc = new Scanner(System.in);

			int pista, voltas, tempo;
			double distancia, previsao;

			pista = sc.nextInt();
			voltas = sc.nextInt();
			tempo = sc.nextInt();

			distancia = (pista * voltas) / 1000.0;

			previsao = (tempo * voltas) / 60.0;

			System.out.println("Análise Preditiva Concluída");
			System.out.println("--");

			System.out.printf("Distância total a ser percorrida: %.2f km.%n", distancia);
			System.out.printf("Previsão de conclusão: %.1f minutos.%n", previsao);

		}

		public static void ex3() {

			Scanner sc = new Scanner(System.in);

			String meta;
			double valor, salario, despesas;
			double saldo, reserva, disponivel, meses;

			meta = sc.nextLine();
			valor = sc.nextDouble();
			salario = sc.nextDouble();
			despesas = sc.nextDouble();

			saldo = salario - despesas;

			reserva = saldo * 0.30;

			disponivel = saldo - reserva;

			meses = valor / disponivel;

			System.out.println("Meta: " + meta + " (R$ " + valor + ")");

			System.out.printf("Salário: R$ %.2f - Despesas: R$ %.2f%n", salario, despesas);

			System.out.printf("Saldo após despesas: R$ %.2f%n", saldo);

			System.out.printf("Reserva fixa (30%%): R$ %.2f%n", reserva);

			System.out.printf("Valor disponível para a meta: R$ %.2f por mês%n", disponivel);

			System.out.printf("Prazo estimado para atingir a meta: %.2f meses%n", meses);

		}

		public static void ex4() {

			Scanner sc = new Scanner(System.in);

			double n1, n2, resultado;
			String operacao;

			n1 = sc.nextDouble();
			n2 = sc.nextDouble();
			sc.nextLine();

			operacao = sc.nextLine();

			if (operacao.equals("1") || operacao.equalsIgnoreCase("Soma")) {

				resultado = n1 + n2;
				System.out.println(n1 + " + " + n2 + " = " + resultado);

			} else if (operacao.equals("2") || operacao.equalsIgnoreCase("Subtração")) {

				resultado = n1 - n2;
				System.out.println(n1 + " - " + n2 + " = " + resultado);

			} else if (operacao.equals("3") || operacao.equalsIgnoreCase("Multiplicação")) {

				resultado = n1 * n2;
				System.out.println(n1 + " * " + n2 + " = " + resultado);

			} else if (operacao.equals("4") || operacao.equalsIgnoreCase("Divisão")) {

				resultado = n1 / n2;
				System.out.println(n1 + " / " + n2 + " = " + resultado);

			} else if (operacao.equals("5") || operacao.equalsIgnoreCase("Resto")) {

				resultado = n1 % n2;
				System.out.println(n1 + " mod " + n2 + " = " + resultado);

			} else if (operacao.equals("6") || operacao.equalsIgnoreCase("Potência")) {

				resultado = Math.pow(n1, n2);
				System.out.println(n1 + " ^ " + n2 + " = " + resultado);

			} else {

				System.out.println("Operação não suportada");

			}

		}

		public static void ex5() {

			Scanner sc = new Scanner(System.in);

			String curso, isento;
			double desconto, mensalidade = 0, valorFinal;

			curso = sc.nextLine();
			isento = sc.nextLine();
			desconto = sc.nextDouble();

			if (curso.equalsIgnoreCase("SI")) {
				mensalidade = 900;
			} else if (curso.equalsIgnoreCase("ADS")) {
				mensalidade = 750;
			} else if (curso.equalsIgnoreCase("CS")) {
				mensalidade = 1150;
			} else if (curso.equalsIgnoreCase("EC")) {
				mensalidade = 1300;
			} else if (curso.equalsIgnoreCase("ES")) {
				mensalidade = 950;
			} else {
				System.out.println("Curso não encontrado");
				return;
			}

			if (isento.equalsIgnoreCase("Sim")) {
				valorFinal = 0;
			} else {
				valorFinal = mensalidade - (mensalidade * desconto / 100);
			}

			System.out.printf("Valor da mensalidade: R$ %.2f%n", valorFinal);

		}

		public static void ex6() {

			Scanner sc = new Scanner(System.in);

			int inteira, meia;
			String dia, nacional;
			double total;

			inteira = sc.nextInt();
			meia = sc.nextInt();
			sc.nextLine();

			dia = sc.nextLine();
			nacional = sc.nextLine();

			total = (inteira * 28.50) + (meia * 14.25);

			if (nacional.equalsIgnoreCase("Sim")) {

				total = (inteira + meia) * 5.00;

			} else if (dia.equalsIgnoreCase("Quarta-feira")) {

				total = (inteira + meia) * 14.50;

			}

			System.out.printf("Total a pagar:%nR$ %.2f%n", total);

		}

		public static void ex7() {

			Scanner sc = new Scanner(System.in);

			double valor, total = 0, parcela;
			int vezes;

			valor = sc.nextDouble();

			while (valor != 0) {

				if (valor < 0) {

					System.out.println("Valor inválido");

				} else {

					total = total + valor;

				}

				valor = sc.nextDouble();

			}

			vezes = sc.nextInt();

			if (vezes == 0 || vezes == 1) {

				System.out.printf("Pagamento à vista: R$ %.0f%n", total);

			} else {

				parcela = total / vezes;

				System.out.printf("Total da compra: R$ %.0f%n", total);

				System.out.printf("Parcelado em %dx de R$ %.2f%n", vezes, parcela);

			}

		}

		public static void ex8() {

			Scanner sc = new Scanner(System.in);

			int opcao;
			double saldo = 0, valor;

			opcao = sc.nextInt();

			while (opcao != 0) {

				if (opcao == 1) {

					System.out.printf("Saldo atual: R$ %.0f%n", saldo);

				} else if (opcao == 2) {

					valor = sc.nextDouble();

					if (valor < 0) {

						System.out.println("Valor inválido");

					} else {

						saldo = saldo + valor;
						System.out.printf("Saldo atual: R$ %.0f%n", saldo);

					}

				} else if (opcao == 3) {

					valor = sc.nextDouble();

					if (valor < 0) {

						System.out.println("Valor inválido");

					} else if (valor > saldo) {

						System.out.println("Saldo insuficiente");

					} else {

						saldo = saldo - valor;
						System.out.printf("Saldo atual: R$ %.0f%n", saldo);

					}

				} else {

					System.out.println("Opção inválida");

				}

				opcao = sc.nextInt();

			}

		}

		public static void ex9() {

			Scanner sc = new Scanner(System.in);

			String[] produtos = new String[1000];
			int[] estoque = new int[1000];

			int opcao, quantidade, produto;
			int contador = 0;

			while (true) {

				System.out.println("1. Adicionar produto");
				System.out.println("2. Realizar entrada no estoque");
				System.out.println("3. Realizar saída no estoque");
				System.out.println("4. Listar estoque");
				System.out.println("0. Sair");

				opcao = sc.nextInt();
				sc.nextLine();

				if (opcao == 1) {

					if (contador == 1000) {

						System.out.println("Limite de produtos atingido!");

					} else {

						produtos[contador] = sc.nextLine();
						estoque[contador] = sc.nextInt();
						sc.nextLine();

						contador++;

						System.out.println("Produto adicionado com sucesso!");

					}

				} else if (opcao == 2) {

					produto = sc.nextInt();
					quantidade = sc.nextInt();

					if (produto < 1 || produto > contador) {

						System.out.println("Produto não encontrado!");

					} else {

						estoque[produto - 1] += quantidade;

						System.out.println("Entrada realizada com sucesso!");

					}

				} else if (opcao == 3) {

					produto = sc.nextInt();
					quantidade = sc.nextInt();

					if (produto < 1 || produto > contador) {

						System.out.println("Produto não encontrado!");

					} else if (quantidade > estoque[produto - 1]) {

						System.out.println("Quantidade indisponível no estoque!");

					} else {

						estoque[produto - 1] -= quantidade;

						System.out.println("Saída realizada com sucesso!");

					}

				} else if (opcao == 4) {

					System.out.println("Estoque atual:");

					for (int i = 0; i < contador; i++) {

						System.out.println("Produto " + (i + 1) + ": " + produtos[i] + " - " + estoque[i] + " unidades");

					}

				} else if (opcao == 0) {

					System.out.println("Encerrando o programa...");
					break;

				} else {

					System.out.println("Opção inválida!");

				}

			}

		}

		public static void ex10() {

			Scanner sc = new Scanner(System.in);

			int meses;
			int crescimento = 0, queda = 0, constante = 0;

			meses = sc.nextInt();

			int[] faturamento = new int[meses];

			for (int i = 0; i < meses; i++) {

				faturamento[i] = sc.nextInt();

			}

			for (int i = 1; i < meses; i++) {

				if (faturamento[i] > faturamento[i - 1]) {
					crescimento++;

				} else if (faturamento[i] < faturamento[i - 1]) {
					queda++;

				} else {
					constante++;

				}

			}

			System.out.println(">> Análise de Faturamento <<");

			System.out.print("Faturamento informado: ");

			for (int i = 0; i < meses; i++) {

				System.out.print(faturamento[i]);

				if (i < meses - 1) {
					System.out.print(", ");
				}

			}

			System.out.println();

			if (crescimento > 0 && queda == 0 && constante == 0) {

				System.out.println("Situação: Crescimento");

			} else if (queda > 0 && crescimento == 0 && constante == 0) {

				System.out.println("Situação: Queda");

			} else if (constante == meses - 1) {

				System.out.println("Situação: Constante");

			} else if (crescimento + constante == meses - 1) {

				System.out.println("Situação: Crescimento");

			} else if (queda + constante == meses - 1) {

				System.out.println("Situação: Queda");

			} else {

				System.out.println("Situação: Sem padrão");

			}
		}

}
