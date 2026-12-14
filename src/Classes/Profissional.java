package Classes;

public class Profissional extends Hospede {
	
	private String empresa;
	
	public Profissional(String nome, String CPF, String telefone, int quantidadePessoas, String empresa) {
		
		super(nome, CPF, telefone, quantidadePessoas);
		this.empresa = empresa;
	}

	public String getEmpresa() {
		return empresa;
	}

	public void setEmpresa(String empresa) {
		this.empresa = empresa;
	}

	@Override
	public String toString() {
		return super.toString() + "\ntipo de hospede: Profissional" + "\nEmpresa: " + empresa;
	}

}
