package Classes;

public class QuartoStandard extends Quarto {

	public QuartoStandard(int numero, Servico cafe, boolean ocupado) {
		super(numero, "Standard", 150.00 , 2, ocupado);
		
		AdicionarServico(cafe);
	}

}
