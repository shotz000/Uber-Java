// Classe abstrata - a corrida pode ser de tipos diferentes (abstração)
public abstract class Corrida {

	private Passageiro passageiro;
	private Motorista motorista;
	private String origem;
	private String destino;
	private double distancia; // em km
	private String status;

	public Corrida(Passageiro passageiro, Motorista motorista, String origem, String destino, double distancia) {
		this.passageiro = passageiro;
		this.motorista = motorista;
		this.origem = origem;
		this.destino = destino;
		this.distancia = distancia;
		this.status = "aguardando";
	}

	// cada tipo de corrida calcula o preco do seu jeito (polimorfismo)
	public abstract double calcularPreco();

	public void iniciar() {
		status = "em andamento";
		motorista.setDisponivel(false);
		System.out.println("\nCorrida iniciada!");
		System.out.println(origem + " -> " + destino);
	}

	public void finalizar() {
		status = "finalizada";
		motorista.setDisponivel(true);
		System.out.println("Corrida finalizada!");
		System.out.printf("Valor: R$ %.2f%n", calcularPreco());
	}

	public void exibir() {
		System.out.println("Passageiro: " + passageiro.getNome());
		System.out.println("Motorista:  " + motorista.getNome());
		System.out.println("Trajeto:    " + origem + " -> " + destino);
		System.out.printf( "Distancia:  %.1f km%n", distancia);
		System.out.printf( "Valor:      R$ %.2f%n", calcularPreco());
		System.out.println("Status:     " + status);
	}

	// getters
	public double getDistancia() {
		return distancia;
	}

	public String getStatus() {
		return status;
	}

	public Passageiro getPassageiro() {
		return passageiro;
	}

	public Motorista getMotorista() {
		return motorista;
	}
}
