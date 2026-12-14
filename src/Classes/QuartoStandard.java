package Classes;

public class QuartoStandard extends Quarto {

	public QuartoStandard(int numero, Servico cafe) {
		super(numero, "Standard", 150.00 , 2);
		
		AdicionarServico(cafe);
	}

}
