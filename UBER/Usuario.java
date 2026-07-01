// Classe abstrata - representa qualquer usuario do sistema
public abstract class Usuario {

	// atributos privados (encapsulamento)
	private String nome;
	private String cpf;
	private double nota;

	public Usuario(String nome, String cpf) {
		this.nome = nome;
		this.cpf = cpf;
		this.nota = 5.0;
	}

	// metodo abstrato - cada usuario se apresenta diferente
	public abstract void exibir();

	// getters e setters
	public String getNome() {
		return nome;
	}

	public String getCpf() {
		return cpf;
	}

	public double getNota() {
		return nota;
	}

	public void setNota(double nota) {
		if (nota >= 1 && nota <= 5) {
			this.nota = nota;
		} else {
			System.out.println("Nota invalida!");
		}
	}
}
