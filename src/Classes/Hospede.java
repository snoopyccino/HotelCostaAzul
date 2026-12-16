package Classes;

public class Hospede {
	
	private String nome;
	private String CPF;
	private String telefone;
	private int id;
	private int quantidadePessoas;
	
	public Hospede(String nome, String CPF, String telefone, int quantidadePessoas, int id) {
		
		this.nome = nome;
		this.CPF = CPF;
		this.telefone = telefone;
		this.quantidadePessoas = quantidadePessoas;
		this.id = id;
	}
	
	
	

	public int getId() {
		return id;
	}




	public void setId(int id) {
		this.id = id;
	}




	public String getNome() {
		return nome;
	}

	public void setNome(String nome) {
		this.nome = nome;
	}

	public String getCPF() {
		return CPF;
	}

	public void setCPF(String cPF) {
		CPF = cPF;
	}

	public String getTelefone() {
		return telefone;
	}

	public void setTelefone(String telefone) {
		this.telefone = telefone;
	}

	public int getQuantidadePessoas() {
		return quantidadePessoas;
	}

	public void setQuantidadePessoas(int quantidadePessoas) {
		this.quantidadePessoas = quantidadePessoas;
	}
	
	@Override
	public String toString() {
		return "Nome: " + nome + "\nCPF: " + CPF + "\nTelefone: " + telefone + "\nQuantidade de pessoas: " + quantidadePessoas + "\nID:" + id + "\nTipo de hospede: Familia" ;
	}
}
