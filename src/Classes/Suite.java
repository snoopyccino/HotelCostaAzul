package Classes;

public class Suite extends Quarto {

	public Suite(int numero, Servico cafe, Servico estacionamento, Servico transfer) {
		super(numero, "Suite", 400.00, 4);
		
		AdicionarServico(cafe);
		AdicionarServico(estacionamento);
		AdicionarServico(transfer);
	}

}
