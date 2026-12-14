package Classes;

public class QuartoLuxo extends Quarto {

	public QuartoLuxo(int numero, Servico cafe, Servico estacionamento) {
		super(numero, "Luxo", 250.00, 3);
		
		AdicionarServico(cafe);
		AdicionarServico(estacionamento);
	}

}
