// UberX - corrida comum (heranca de Corrida)
public class CorridaComum extends Corrida {

	public CorridaComum(Passageiro passageiro, Motorista motorista, String origem, String destino, double distancia) {
		super(passageiro, motorista, origem, destino, distancia);
	}

	// polimorfismo: preco do tipo comum
	@Override
	public double calcularPreco() {
		return 5.0 + (getDistancia() * 1.80);
	}
}
