package Classes;

public class Turista extends Hospede {
	
	private String destino;

	public Turista(String nome, String CPF, String telefone, int quantidadePessoas, String destino, int id) {
		super(nome, CPF, telefone, quantidadePessoas, id);
		this.destino = destino;
	}

	public String getDestino() {
		return destino;
	}

	public void setDestino(String destino) {
		this.destino = destino;
	}
	
	@Override
	public String toString() {
		return super.toString() + "\nTipo de Hospede: Turista" + "\nDestino: " + destino;
	}


}
