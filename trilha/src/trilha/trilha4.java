package trilha;

	import java.util.Scanner;

	public class trilha4 {
		static Scanner sc = new Scanner(System.in);

		public static void main(String[] args) {

			ex1();
		}

		public static void ex1() {

			int quantidadeAlunos = sc.nextInt();
			double[] notas = new double[quantidadeAlunos];

			for (int i = 0; i < quantidadeAlunos; i++) {
				notas[i] = sc.nextDouble();
			}

			double soma = 0;
			double maiorNota = notas[0];
			double menorNota = notas[0];
			int aprovados = 0;
			int reprovados = 0;

			for (int i = 0; i < quantidadeAlunos; i++) {
				double notaAtual = notas[i];
				soma += notaAtual;

				if (notaAtual > maiorNota) {
					maiorNota = notaAtual;
				}
				if (notaAtual < menorNota) {
					menorNota = notaAtual;
				}

				if (notaAtual >= 6.0) {
					aprovados++;
				} else {
					reprovados++;
				}
			}

			double media = soma / quantidadeAlunos;

			System.out.println(">> Resultado da Turma <<");
			System.out.print("Notas informadas: ");
			for (int i = 0; i < quantidadeAlunos; i++) {

				if (notas[i] % 1 == 0) {
					System.out.printf("%.0f", notas[i]);
				} else {
					System.out.print(notas[i]);
				}

				if (i < quantidadeAlunos - 1) {
					System.out.print(", ");
				}
			}
			System.out.println("\n");

			if (media % 1 == 0) {
				System.out.printf("📈 Média da turma: %.0f%n", media);
			} else {
				System.out.printf("📈 Média da turma: %.2f%n", media);
			}

			if (maiorNota % 1 == 0) {
				System.out.printf("🏆 Maior nota: %.0f%n", maiorNota);
			} else {
				System.out.println("🏆 Maior nota: " + maiorNota);
			}

			if (menorNota % 1 == 0) {
				System.out.printf("🔻 Menor nota: %.0f%n", menorNota);
			} else {
				System.out.println("🔻 Menor nota: " + menorNota);
			}

			System.out.println("✅ Aprovados: " + aprovados);
			System.out.println("❌ Reprovados: " + reprovados);
			System.out.println();

			if (reprovados == 0) {
				System.out.println("Situação geral: Todos os alunos foram aprovados");
			} else {
				System.out.println("Situação geral: Nem todos os alunos foram aprovados.");
			}

		}

		public static void ex2() {

			int quantidadeMeses = sc.nextInt();
			double[] faturamento = new double[quantidadeMeses];

			// 2. Receber os valores de faturamento mensal e armazenar no vetor
			for (int i = 0; i < quantidadeMeses; i++) {
				faturamento[i] = sc.nextDouble();
			}

			// 3. Variáveis de controle para analisar a sequência
			boolean subiu = false;
			boolean caiu = false;

			// Começa do índice 1 para comparar cada mês (i) com o anterior (i - 1)
			for (int i = 1; i < quantidadeMeses; i++) {
				if (faturamento[i] > faturamento[i - 1]) {
					subiu = true;
				} else if (faturamento[i] < faturamento[i - 1]) {
					caiu = true;
				}
			}

			// 4. Exibir os resultados conforme o Cenário de Testes
			System.out.println(">> Análise de Faturamento <<");
			System.out.println();
			System.out.print("💰 Faturamento informado: ");

			for (int i = 0; i < quantidadeMeses; i++) {
				if (faturamento[i] % 1 == 0) {
					System.out.printf("%.0f", faturamento[i]);
				} else {
					System.out.print(faturamento[i]);
				}

				if (i < quantidadeMeses - 1) {
					System.out.print(", ");
				}
			}
			System.out.println();

			// 5. Definir a situação com base nas comparações
			String situacao;
			if (!subiu && !caiu) {
				situacao = "Constante";
			} else if (subiu && !caiu) {
				situacao = "Crescimento";
			} else if (caiu && !subiu) {
				situacao = "Queda";
			} else {
				situacao = "Sem padrão";
			}

			System.out.println("📉 Situação: " + situacao);

		}

		public static void ex3() {

			String nomeProjeto = sc.nextLine();

			// 2. Ler a quantidade de doações e o valor da meta financeira
			int quantidadeDoacoes = sc.nextInt();
			double meta = sc.nextDouble();

			// 3. Solicitar o valor de cada doação e armazenar em um vetor
			double[] doacoes = new double[quantidadeDoacoes];
			for (int i = 0; i < quantidadeDoacoes; i++) {
				doacoes[i] = sc.nextDouble();
			}

			// 4. Calcular total arrecadado e identificar a maior doação
			double totalArrecadado = 0;
			double maiorDoacao = doacoes[0];

			for (int i = 0; i < quantidadeDoacoes; i++) {
				totalArrecadado += doacoes[i];

				if (doacoes[i] > maiorDoacao) {
					maiorDoacao = doacoes[i];
				}
			}

			// 5. Exibir os resultados conforme o Cenário de Testes
			System.out.println(">> Resumo das Doações <<");
			System.out.println();
			System.out.println("Projeto: " + nomeProjeto);
			System.out.print("Doações recebidas: ");

			for (int i = 0; i < quantidadeDoacoes; i++) {
				if (doacoes[i] % 1 == 0) {
					System.out.printf("%.0f", doacoes[i]);
				} else {
					System.out.print(doacoes[i]);
				}

				if (i < quantidadeDoacoes - 1) {
					System.out.print(", ");
				}
			}
			System.out.println("\n");

			if (totalArrecadado % 1 == 0) {
				System.out.printf("💵 Total arrecadado: %.0f%n", totalArrecadado);
			} else {
				System.out.printf("💵 Total arrecadado: %.2f%n", totalArrecadado);
			}

			if (maiorDoacao % 1 == 0) {
				System.out.printf("🏆 Maior doação: %.0f%n", maiorDoacao);
			} else {
				System.out.printf("🏆 Maior doação: %.2f%n", maiorDoacao);
			}

			// 6. Verificar e informar se a meta foi atingida
			if (totalArrecadado >= meta) {
				System.out.println("✅ Situação: Meta atingida");
			} else {
				System.out.println("⚠️ Situação: Meta não atingida");
			}
		}

		public static void ex4() {

			int quantidade = sc.nextInt();

			double[] farmaciaA = new double[quantidade];
			double[] farmaciaB = new double[quantidade];

			// 2. Receber os preços na Farmácia A
			for (int i = 0; i < quantidade; i++) {
				farmaciaA[i] = sc.nextDouble();
			}

			// 3. Receber os preços na Farmácia B
			for (int i = 0; i < quantidade; i++) {
				farmaciaB[i] = sc.nextDouble();
			}

			// 4. Comparar preços item a item e calcular os totais[cite: 5]
			int maisBaratosA = 0;
			int maisBaratosB = 0;
			int mesmoPreco = 0;
			double totalA = 0;
			double totalB = 0;

			for (int i = 0; i < quantidade; i++) {
				totalA += farmaciaA[i];
				totalB += farmaciaB[i];

				if (farmaciaA[i] < farmaciaB[i]) {
					maisBaratosA++;
				} else if (farmaciaB[i] < farmaciaA[i]) {
					maisBaratosB++;
				} else {
					mesmoPreco++;
				}
			}

			// 5. Exibir os resultados conforme o Cenário de Testes[cite: 5]
			System.out.println("💊 FARMAZOOM");

			System.out.print("Farmácia A: ");
			for (int i = 0; i < quantidade; i++) {
				if (farmaciaA[i] % 1 == 0) {
					System.out.printf("%.0f", farmaciaA[i]);
				} else {
					System.out.print(farmaciaA[i]);
				}
				if (i < quantidade - 1) {
					System.out.print(", ");
				}
			}
			System.out.println();

			System.out.print("Farmácia B: ");
			for (int i = 0; i < quantidade; i++) {
				if (farmaciaB[i] % 1 == 0) {
					System.out.printf("%.0f", farmaciaB[i]);
				} else {
					System.out.print(farmaciaB[i]);
				}
				if (i < quantidade - 1) {
					System.out.print(", ");
				}
			}
			System.out.println("\n");

			System.out.println("💸 Produtos mais Baratos");
			System.out.println("Na Farmácia A: " + maisBaratosA);
			System.out.println("Na Farmácia B: " + maisBaratosB);
			System.out.println("Mesmo preço: " + mesmoPreco);
			System.out.println();

			System.out.println("💰 Total");
			if (totalA % 1 == 0) {
				System.out.printf("Farmácia A: R$ %.0f%n", totalA);
			} else {
				System.out.printf("Farmácia A: R$ %.2f%n", totalA);
			}

			if (totalB % 1 == 0) {
				System.out.printf("Farmácia B: R$ %.0f%n", totalB);
			} else {
				System.out.printf("Farmácia B: R$ %.2f%n", totalB);
			}
			System.out.println();

			// 6. Informar qual farmácia é mais vantajosa no total[cite: 5]
			System.out.println("🏆 Melhor opção");
			if (totalA < totalB) {
				System.out.println("Farmácia A");
			} else if (totalB < totalA) {
				System.out.println("Farmácia B");
			} else {
				System.out.println("Empate");
			}
		}

		public static void ex5() {

			String palavra = sc.next().toUpperCase();
			char[] palavraSecreta = palavra.toCharArray();
			int tamanho = palavraSecreta.length;

			// Pular linhas para que a palavra não fique visível no console
			for (int i = 0; i < 30; i++) {
				System.out.println();
			}

			// 2. Criar vetor auxiliar do mesmo tamanho preenchido com '_'
			char[] estadoAtual = new char[tamanho];
			for (int i = 0; i < tamanho; i++) {
				estadoAtual[i] = '_';
			}

			int erros = 0;
			boolean venceu = false;

			// 3. Loop das rodadas enquanto não vencer e erros < 7
			while (!venceu && erros < 7) {
				char letra = sc.next().toUpperCase().charAt(0);
				boolean acertou = false;

				// Verificar se a letra existe e revelar todas as ocorrências[cite: 6]
				for (int i = 0; i < tamanho; i++) {
					if (palavraSecreta[i] == letra) {
						estadoAtual[i] = letra;
						acertou = true;
					}
				}

				// Se a letra não existir na palavra, contabiliza um erro[cite: 6]
				if (!acertou) {
					erros++;
				}

				// 4. Exibir estado atual da palavra e quantidade de erros[cite: 6]
				System.out.print("Forca: ");
				for (int i = 0; i < tamanho; i++) {
					System.out.print(estadoAtual[i]);
					if (i < tamanho - 1) {
						System.out.print(" ");
					}
				}
				System.out.println();
				System.out.println("Erros: " + erros);
				System.out.println();

				// 5. Verificar se todas as letras já foram descobertas[cite: 6]
				venceu = true;
				for (int i = 0; i < tamanho; i++) {
					if (estadoAtual[i] == '_') {
						venceu = false;
						break;
					}
				}
			}

			// 6. Exibir mensagem final de vitória ou derrota[cite: 6]
			if (venceu) {
				System.out.println("Parabéns! Você descobriu a palavra.");
			} else {
				System.out.println("Você perdeu! A palavra era: " + palavra);
			}

		}

		public static void ex6() {

			int quantidadeDias = sc.nextInt();
			double[] pesos = new double[quantidadeDias];

			// 2. Receber os pesos correspondentes a cada dia e armazenar no vetor
			for (int i = 0; i < quantidadeDias; i++) {
				pesos[i] = sc.nextDouble();
			}

			// 3. Identificar o maior e o menor peso e os dias em que ocorreram
			double maiorPeso = pesos[0];
			int diaMaiorPeso = 1;
			double menorPeso = pesos[0];
			int diaMenorPeso = 1;

			for (int i = 1; i < quantidadeDias; i++) {
				if (pesos[i] > maiorPeso) {
					maiorPeso = pesos[i];
					diaMaiorPeso = i + 1;
				}
				if (pesos[i] < menorPeso) {
					menorPeso = pesos[i];
					diaMenorPeso = i + 1;
				}
			}

			// 4. Exibir todos os pesos informados[cite: 8]
			System.out.print("Pesos informados: ");
			for (int i = 0; i < quantidadeDias; i++) {
				if (pesos[i] % 1 == 0) {
					System.out.printf("%.0f", pesos[i]);
				} else {
					System.out.print(pesos[i]);
				}

				if (i < quantidadeDias - 1) {
					System.out.print(", ");
				}
			}
			System.out.println();

			// Exibir maior e menor peso com os respectivos dias[cite: 8]
			if (maiorPeso % 1 == 0) {
				System.out.printf("Maior peso: %.0f kg (Dia %d)%n", maiorPeso, diaMaiorPeso);
			} else {
				System.out.printf("Maior peso: %.1f kg (Dia %d)%n", maiorPeso, diaMaiorPeso);
			}

			if (menorPeso % 1 == 0) {
				System.out.printf("Menor peso: %.0f kg (Dia %d)%n", menorPeso, diaMenorPeso);
			} else {
				System.out.printf("Menor peso: %.1f kg (Dia %d)%n", menorPeso, diaMenorPeso);
			}
			System.out.println();

			// 5. Mostrar o gráfico de barras no terminal[cite: 8]
			System.out.println("Gráfico de evolução:");
			for (int i = 0; i < quantidadeDias; i++) {
				System.out.print("Dia " + (i + 1) + " | ");

				// Cada bloco '█' representa 5 kg[cite: 8]
				int quantidadeBlocos = (int) (pesos[i] / 5);
				for (int b = 0; b < quantidadeBlocos; b++) {
					System.out.print("█");
				}

				// Exibir o valor exato do peso ao lado da barra[cite: 8]
				if (pesos[i] % 1 == 0) {
					System.out.printf(" %.0f%n", pesos[i]);
				} else {
					System.out.printf(" %.1f%n", pesos[i]);
				}
			}
		}

		public static void ex7() {
			double[] transacoes = new double[1000];
			int quantidadeValidas = 0;

			// 2. Ler as entradas até encontrar -1 ou atingir o limite de 1000 operações
			while (true) {
				double valor = sc.nextDouble();

				// O valor -1 indica o fim da entrada de dados
				if (valor == -1) {
					break;
				}

				// O valor 0 cancela a última transação válida (se houver alguma)
				if (valor == 0) {
					if (quantidadeValidas > 0) {
						quantidadeValidas--;
					}
				} else {
					// Registra depósito (positivo) ou saque (negativo) se houver espaço no vetor
					if (quantidadeValidas < 1000) {
						transacoes[quantidadeValidas] = valor;
						quantidadeValidas++;
					}
				}
			}

			// 3. Calcular o saldo final somando apenas as transações que permaneceram
			// válidas
			double saldoFinal = 0;
			for (int i = 0; i < quantidadeValidas; i++) {
				saldoFinal += transacoes[i];
			}

			// 4. Exibir o saldo final conforme o Cenário de Testes
			if (saldoFinal % 1 == 0) {
				System.out.printf("Saldo final: %.0f%n", saldoFinal);
			} else {
				System.out.printf("Saldo final: %.2f%n", saldoFinal);
			}
		}

		public static void ex8() {
			String[] nomes = new String[1000];
			int[] quantidades = new int[1000];
			int totalProdutos = 0;

			int opcao;

			// 2. Exibir o menu continuamente até que o usuário digite 0
			do {
				System.out.println("\nMenu de Opções");
				System.out.println("1. Adicionar produto");
				System.out.println("2. Realizar entrada no estoque");
				System.out.println("3. Realizar saída no estoque");
				System.out.println("4. Listar estoque");
				System.out.println("0. Sair");

				opcao = sc.nextInt();
				sc.nextLine(); // Limpa o buffer do teclado após ler o número

				switch (opcao) {
				case 1:
					// Impede cadastro se atingir o limite de 1000 produtos
					if (totalProdutos >= 1000) {
						System.out.println("Limite máximo de 1000 produtos atingido!");
					} else {
						String nome = sc.nextLine();
						int qtdInicial = sc.nextInt();

						nomes[totalProdutos] = nome;
						quantidades[totalProdutos] = qtdInicial;
						totalProdutos++;

						System.out.println("Produto adicionado com sucesso!");
					}
					break;

				case 2:
					if (totalProdutos == 0) {
						System.out.println("Nenhum produto cadastrado.");
					} else {
						int numProduto = sc.nextInt();
						int qtdEntrada = sc.nextInt();

						// Converte o número do produto (base 1) para índice do vetor (base 0)[cite: 10]
						int indice = numProduto - 1;

						if (indice >= 0 && indice < totalProdutos && qtdEntrada > 0) {
							quantidades[indice] += qtdEntrada;
							System.out.println("Entrada realizada com sucesso!");
						} else {
							System.out.println("Produto inválido ou quantidade incorreta.");
						}
					}
					break;

				case 3:
					if (totalProdutos == 0) {
						System.out.println("Nenhum produto cadastrado.");
					} else {
						int numProduto = sc.nextInt();
						int qtdSaida = sc.nextInt();

						int indice = numProduto - 1;

						if (indice >= 0 && indice < totalProdutos) {
							// Não permite retirada maior do que a disponível em estoque[cite: 10]
							if (qtdSaida > quantidades[indice]) {
								System.out.println("Quantidade indisponível em estoque!");
							} else if (qtdSaida > 0) {
								quantidades[indice] -= qtdSaida;
								System.out.println("Saída realizada com sucesso!");
							}
						} else {
							System.out.println("Produto inválido.");
						}
					}
					break;

				case 4:
					// Caso não existam produtos cadastrados, informa ao usuário[cite: 10]
					if (totalProdutos == 0) {
						System.out.println("Nenhum produto cadastrado no estoque.");
					} else {
						System.out.println("Estoque atual:");
						for (int i = 0; i < totalProdutos; i++) {
							System.out
									.println("Produto " + (i + 1) + ": " + nomes[i] + " - " + quantidades[i] + " unidades");
						}
					}
					break;

				case 0:
					System.out.println("Encerrando o programa...");
					break;

				default:
					System.out.println("Opção inválida!");
					break;
				}
			} while (opcao != 0);
		}

		public static void ex9() {
			String[] tarefas = new String[1000];
			boolean[] concluidas = new boolean[1000];
			int totalTarefas = 0;

			int opcao;

			// 2. Exibir repetidamente o menu até que o usuário escolha a opção 0
			do {
				System.out.println("\nMenu de Opções");
				System.out.println("1. Adicionar tarefa");
				System.out.println("2. Listar tarefas");
				System.out.println("3. Marcar concluída");
				System.out.println("4. Exibir pendentes");
				System.out.println("0. Sair");

				opcao = sc.nextInt();
				sc.nextLine(); // Limpa o buffer do teclado após ler o número

				switch (opcao) {
				case 1:
					if (totalTarefas >= 1000) {
						System.out.println("Limite máximo de tarefas atingido!");
					} else {
						String descricao = sc.nextLine();
						tarefas[totalTarefas] = descricao;
						concluidas[totalTarefas] = false;
						totalTarefas++;

						System.out.println("Tarefa adicionada com sucesso!");
					}
					break;

				case 2:
					// Caso não existam tarefas cadastradas, informa ao usuário
					if (totalTarefas == 0) {
						System.out.println("Nenhuma tarefa cadastrada.");
					} else {
						System.out.println("Lista de tarefas:");
						for (int i = 0; i < totalTarefas; i++) {
							String status = concluidas[i] ? "[X]" : "[ ]";
							System.out.println((i + 1) + " - " + status + " " + tarefas[i]);
						}
					}
					break;

				case 3:
					if (totalTarefas == 0) {
						System.out.println("Nenhuma tarefa cadastrada.");
					} else {
						int numTarefa = sc.nextInt();
						int indice = numTarefa - 1;

						if (indice >= 0 && indice < totalTarefas) {
							concluidas[indice] = true;
							System.out.println("Tarefa " + numTarefa + " marcada como concluída.");
						} else {
							System.out.println("Tarefa inválida!");
						}
					}
					break;

				case 4:
					if (totalTarefas == 0) {
						System.out.println("Nenhuma tarefa cadastrada.");
					} else {
						boolean temPendentes = false;
						for (int i = 0; i < totalTarefas; i++) {
							if (!concluidas[i]) {
								temPendentes = true;
								break;
							}
						}

						if (!temPendentes) {
							System.out.println("Nenhuma tarefa pendente!");
						} else {
							System.out.println("Tarefas pendentes:");
							for (int i = 0; i < totalTarefas; i++) {
								if (!concluidas[i]) {
									System.out.println((i + 1) + " - [ ] " + tarefas[i]);
								}
							}
						}
					}
					break;

				case 0:
					System.out.println("Encerrando o programa...");
					break;

				default:
					// Mensagem de erro para opções inválidas
					System.out.println("Opção inválida!");
					break;
				}
			} while (opcao != 0);
		}

		public static void ex10() {

			int qtdA = sc.nextInt();
			int[] jogadorA = new int[qtdA];
			for (int i = 0; i < qtdA; i++) {
				jogadorA[i] = sc.nextInt();
			}

			// 2. Ler quantidade e números das figurinhas do segundo jogador (Jogador B)
			int qtdB = sc.nextInt();
			int[] jogadorB = new int[qtdB];
			for (int i = 0; i < qtdB; i++) {
				jogadorB[i] = sc.nextInt();
			}

			// Vetores auxiliares para armazenar os resultados
			int[] comuns = new int[Math.min(qtdA, qtdB)];
			int qtdComuns = 0;

			int[] apenasA = new int[qtdA];
			int qtdApenasA = 0;

			int[] apenasB = new int[qtdB];
			int qtdApenasB = 0;

			// 3. Separar o que é comum e o que é exclusivo do Jogador A
			for (int i = 0; i < qtdA; i++) {
				boolean encontrada = false;
				for (int j = 0; j < qtdB; j++) {
					if (jogadorA[i] == jogadorB[j]) {
						encontrada = true;
						break;
					}
				}

				if (encontrada) {
					// Evita duplicar na lista de comuns caso um jogador tenha repetidas
					boolean jaNaLista = false;
					for (int k = 0; k < qtdComuns; k++) {
						if (comuns[k] == jogadorA[i]) {
							jaNaLista = true;
							break;
						}
					}
					if (!jaNaLista) {
						comuns[qtdComuns] = jogadorA[i];
						qtdComuns++;
					}
				} else {
					apenasA[qtdApenasA] = jogadorA[i];
					qtdApenasA++;
				}
			}

			// 4. Identificar o que é exclusivo do Jogador B
			for (int i = 0; i < qtdB; i++) {
				boolean encontrada = false;
				for (int j = 0; j < qtdA; j++) {
					if (jogadorB[i] == jogadorA[j]) {
						encontrada = true;
						break;
					}
				}

				if (!encontrada) {
					apenasB[qtdApenasB] = jogadorB[i];
					qtdApenasB++;
				}
			}

			// 5. Exibir os resultados conforme o Cenário de Testes
			System.out.print("Figurinhas em comum: ");
			for (int i = 0; i < qtdComuns; i++) {
				System.out.print(comuns[i]);
				if (i < qtdComuns - 1) {
					System.out.print(", ");
				}
			}
			System.out.println("\n");

			System.out.print("Apenas jogador A: ");
			for (int i = 0; i < qtdApenasA; i++) {
				System.out.print(apenasA[i]);
				if (i < qtdApenasA - 1) {
					System.out.print(", ");
				}
			}
			System.out.println();

			System.out.print("Apenas jogador B: ");
			for (int i = 0; i < qtdApenasB; i++) {
				System.out.print(apenasB[i]);
				if (i < qtdApenasB - 1) {
					System.out.print(", ");
				}
			}
			System.out.println("\n");

			// 6. Calcular quantidade de trocas possíveis (menor valor entre os exclusivos
			// de A e B)[cite: 12]
			int trocasPossiveis = Math.min(qtdApenasA, qtdApenasB);
			System.out.println("Quantidade de trocas possíveis: " + trocasPossiveis);

		}
	}



