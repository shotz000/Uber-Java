// Motorista tambem herda de Usuario (heranca)
public class Motorista extends Usuario {

	private String cnh;
	private String veiculo;
	private String placa;
	private boolean disponivel;

	public Motorista(String nome, String cpf, String cnh, String veiculo, String placa) {
		super(nome, cpf);
		this.cnh = cnh;
		this.veiculo = veiculo;
		this.placa = placa;
		this.disponivel = true;
	}

	public boolean isDisponivel() {
		return disponivel;
	}

	public void setDisponivel(boolean disponivel) {
		this.disponivel = disponivel;
	}

	public String getVeiculo() {
		return veiculo;
	}

	public String getPlaca() {
		return placa;
	}

	// sobrescrita do metodo abstrato (polimorfismo)
	@Override
	public void exibir() {
		System.out.println("=== MOTORISTA ===");
		System.out.println("Nome: " + getNome());
		System.out.println("CPF:  " + getCpf());
		System.out.println("CNH:  " + cnh);
		System.out.println("Veiculo: " + veiculo + " - " + placa);
		System.out.println("Nota: " + getNota());
		System.out.println("Disponivel: " + (disponivel ? "Sim" : "Nao"));
	}
}
