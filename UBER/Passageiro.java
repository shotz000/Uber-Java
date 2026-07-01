// Passageiro herda de Usuario (heranca)
public class Passageiro extends Usuario {

	private String email;

	public Passageiro(String nome, String cpf, String email) {
		super(nome, cpf);
		this.email = email;
	}

	public String getEmail() {
		return email;
	}

	// sobrescrita do metodo abstrato (polimorfismo)
	@Override
	public void exibir() {
		System.out.println("=== PASSAGEIRO ===");
		System.out.println("Nome: " + getNome());
		System.out.println("CPF:  " + getCpf());
		System.out.println("Email: " + email);
		System.out.println("Nota: " + getNota());
	}
}
