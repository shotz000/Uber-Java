// UberBlack - corrida executiva (heranca de Corrida)
public class CorridaExecutiva extends Corrida {

	public CorridaExecutiva(Passageiro passageiro, Motorista motorista, String origem, String destino, double distancia) {
		super(passageiro, motorista, origem, destino, distancia);
	}

	// polimorfismo: preco mais caro por ser executiva
	@Override
	public double calcularPreco() {
		return 8.0 + (getDistancia() * 3.20);
	}
}
