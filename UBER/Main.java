import java.util.ArrayList;
import java.util.Scanner;

public class Main {

	static Scanner sc = new Scanner(System.in);

	// listas do sistema
	static ArrayList<Passageiro> passageiros = new ArrayList<>();
	static ArrayList<Motorista>  motoristas  = new ArrayList<>();
	static ArrayList<Corrida>    corridas    = new ArrayList<>();

	public static void main(String[] args) {

		// dados de exemplo pra ja comecar com algo no sistema
		passageiros.add(new Passageiro("Ana Lima",    "111.222.333-44", "ana@email.com"));
		passageiros.add(new Passageiro("Bruno Costa", "555.666.777-88", "bruno@email.com"));

		motoristas.add(new Motorista("Carlos Souza",  "999.888.777-66", "CNH-001", "Onix Prata",  "ABC-1234"));
		motoristas.add(new Motorista("Diego Ferreira","333.222.111-00", "CNH-002", "HB20 Branco", "XYZ-9876"));

		int opcao;

		do {
			System.out.println("\n========== UBER ==========");
			System.out.println("1 - Listar passageiros");
			System.out.println("2 - Listar motoristas");
			System.out.println("3 - Solicitar corrida");
			System.out.println("4 - Ver corridas realizadas");
			System.out.println("0 - Sair");
			System.out.print("Opcao: ");
			opcao = sc.nextInt();
			sc.nextLine();

			if (opcao == 1) listarPassageiros();
			else if (opcao == 2) listarMotoristas();
			else if (opcao == 3) solicitarCorrida();
			else if (opcao == 4) listarCorridas();
			else if (opcao != 0) System.out.println("Opcao invalida.");

		} while (opcao != 0);

		System.out.println("Encerrando...");
		sc.close();
	}

	static void listarPassageiros() {
		System.out.println("\n--- Passageiros ---");
		for (int i = 0; i < passageiros.size(); i++) {
			System.out.println((i + 1) + ".");
			passageiros.get(i).exibir();  // polimorfismo
		}
	}

	static void listarMotoristas() {
		System.out.println("\n--- Motoristas ---");
		for (int i = 0; i < motoristas.size(); i++) {
			System.out.println((i + 1) + ".");
			motoristas.get(i).exibir();   // polimorfismo
		}
	}

	static void solicitarCorrida() {

		// escolher passageiro
		listarPassageiros();
		System.out.print("Escolha o passageiro: ");
		int ip = sc.nextInt() - 1;
		sc.nextLine();

		if (ip < 0 || ip >= passageiros.size()) {
			System.out.println("Passageiro invalido.");
			return;
		}

		// encontrar motorista disponivel
		Motorista motorista = null;
		for (Motorista m : motoristas) {
			if (m.isDisponivel()) {
				motorista = m;
				break;
			}
		}

		if (motorista == null) {
			System.out.println("Nenhum motorista disponivel no momento.");
			return;
		}

		System.out.println("Motorista encontrado: " + motorista.getNome() + " - " + motorista.getVeiculo());

		System.out.print("Origem: ");
		String origem = sc.nextLine();

		System.out.print("Destino: ");
		String destino = sc.nextLine();

		System.out.print("Distancia estimada (km): ");
		double dist = sc.nextDouble();
		sc.nextLine();

		System.out.println("Tipo: 1 - Comum  2 - Executiva");
		System.out.print("Escolha: ");
		int tipo = sc.nextInt();
		sc.nextLine();

		Corrida corrida;

		if (tipo == 2) {
			corrida = new CorridaExecutiva(passageiros.get(ip), motorista, origem, destino, dist);
		} else {
			corrida = new CorridaComum(passageiros.get(ip), motorista, origem, destino, dist);
		}

		corrida.iniciar();
		corrida.finalizar();
		corridas.add(corrida);
	}

	static void listarCorridas() {
		if (corridas.isEmpty()) {
			System.out.println("Nenhuma corrida realizada ainda.");
			return;
		}
		System.out.println("\n--- Historico de Corridas ---");
		for (int i = 0; i < corridas.size(); i++) {
			System.out.println("\nCorrida " + (i + 1) + ":");
			corridas.get(i).exibir();
		}
	}
}
