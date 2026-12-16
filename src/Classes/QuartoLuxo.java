package Classes;

public class QuartoLuxo extends Quarto {

	public QuartoLuxo(int numero, Servico cafe, Servico estacionamento, boolean ocupado) {
		super(numero, "Luxo", 250.00, 3, ocupado);
		
		AdicionarServico(cafe);
		AdicionarServico(estacionamento);
	}

}
