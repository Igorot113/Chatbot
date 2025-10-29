package main;

import java.util.HashSet;
import java.util.Scanner;

public class Program {
	public static void main(String[] args) {
		System.out.println("Olá me chamo Ariana, como posso te ajudar hoje.");
		Chat();
	}

	static void Chat() {
		Scanner scanner = new Scanner(System.in);
		boolean verif = true;
		HashSet<String> palavras = new HashSet<String>();
		palavras.add("boletim");
		palavras.add("rematricula");
		palavras.add("notas");
		palavras.add("historico");
		while (verif) {
			boolean existePalavra = false;
			System.out.print("Digite sua resposta: ");
			String resposta = scanner.next();
			String respostas2;
			String resolucao = "Resolveu seu problema? y/n ";
			for (String palavra : palavras) {
				if (!resposta.equals(palavra)) {
					continue;
				} else {
					existePalavra = true;
					break;
				}
			}
			if (existePalavra) {
				switch (resposta) {
				case "boletim": {
					Respostas("boletim");
					System.out.println(resolucao);
					respostas2 = scanner.next();
					if (respostas2.equals("y")) {
						Respostas("resultadoBom");
						verif = false;
						break;
					} else {
						Respostas("resultadoRuim");
						verif = false;
						break;
					}
				}
				case "rematricula": {
					Respostas("rematricula");
					System.out.println(resolucao);
					respostas2 = scanner.next();
					if (respostas2.equals("y")) {
						Respostas("resultadoBom");
						verif = false;
						break;
					} else {
						Respostas("resultadoRuim");
						verif = false;
						break;
					}
				}
				case "notas": {
					Respostas("notas");
					System.out.println(resolucao);
					respostas2 = scanner.next();
					if (respostas2.equals("y")) {
						Respostas("resultadoBom");
						verif = false;
						break;
					} else {
						Respostas("resultadoRuim");
						verif = false;
						break;
					}
				}
				case "historico": {
					Respostas("historico");
					System.out.println(resolucao);
					respostas2 = scanner.next();
					if (respostas2.equals("y")) {
						Respostas("resultadoBom");
						verif = false;
						break;
					} else {
						Respostas("resultadoRuim");
						verif = false;
						break;
					}
				}
				}
			} else {
				System.out.println("Não, entendi sua duvida");
				continue;
			}
		}
		scanner.close();
	}

	static void Respostas(String resposta) {
		Scanner leia = new Scanner(System.in);
		switch (resposta) {
		case "boletim": {
			System.out.println(
					"Entendo para poder acessar o boletim de notas do aluno você pode acessar esse link e dentro dele precisa-se informar a matrícula e CPF do aluno.");
			break;
		}
		case "rematricula": {
			System.out.println("Como você deseja fazer a rematrícula ?\n1. Pelo site.\n2. Por aqui.");
			System.out.print("Digite a opção 1|2: ");
			int opcao = leia.nextInt();
			if (opcao == 1) {
				System.out.println(
						"Para fazer a rematricula pelo site basta acessar esse link onde voce loga com os dados do aluno (CPF e matricula) e vai na aba de rematricula.");
				break;
			} else {
				System.out.println(
						"Para eu possa fazer a rematricula porfavor digite o seu email onde irei te mandar um email para fazer rematricula");
				break;
			}
		}
		case "notas": {
			System.out.println(
					"Para você possa acessar as notas do aluno basta ir a esse link e logar com a matrícula e CPF do aluno e acessar a aba de notas");
			break;
		}
		case "historico": {
			System.out.println(
					"Para poder fazer o download do historico do aluno basta entrar nesse link colocar os dados do aluno, clicar na aba dados do aluno e no canto superior direito tem um botao documento onde clicando nele você tem o link que ira baixar o historico do aluno");
			break;
		}
		case "resultadoBom": {
			System.out.println("Que otimo, fico feliz em poder ter ajudado!");
		}
		case "resultadoRuim": {
			System.out.println(
					"Caso nao conseguie acessar as informações do aluno entre em contato com (34)1111-1111 número da secretaria onde eles podem te ajudar");
		}
		}
		leia.close();
	}
}