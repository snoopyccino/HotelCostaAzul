package Classes;

public class Suite extends Quarto {

	public Suite(int numero, Servico cafe, Servico estacionamento, Servico transfer, boolean ocupado) {
		super(numero, "Suite", 400.00, 4, ocupado);
		
		AdicionarServico(cafe);
		AdicionarServico(estacionamento);
		AdicionarServico(transfer);
	}

}
