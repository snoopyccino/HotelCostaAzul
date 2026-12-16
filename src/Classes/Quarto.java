package Classes;

import java.util.ArrayList;
import java.util.List;

public class Quarto {
	
	private int numero;
	private String categoria;
	private double valorDiaria;
	private int capacidade;
	private boolean ocupado;
	private List<Servico> servicosInclusos;
	
	public Quarto(int numero, String categoria, double valorDiaria, int capacidade, boolean ocupado) {
		
		this.numero = numero;
		this.categoria = categoria;
		this.valorDiaria = valorDiaria;
		this.capacidade = capacidade;
		this.servicosInclusos = new ArrayList<>();
		this.ocupado = ocupado;
	}

	
	public boolean isOcupado() {
		return ocupado;
	}


	public void setOcupado(boolean ocupado) {
		this.ocupado = ocupado;
	}
	
public String situacaoQuarto() {
	if(ocupado == true) {
		return "Disponivel";
	} else if(ocupado == false) {
		return "Ocupado";
	}
	return null;
}

	public int getNumero() {
		return numero;
	}

	public void setNumero(int numero) {
		this.numero = numero;
	}

	public String getCategoria() {
		return categoria;
	}

	public void setCategoria(String categoria) {
		this.categoria = categoria;
	}

	public double getValorDiaria() {
		return valorDiaria;
	}

	public void setValorDiaria(double valorDiaria) {
		this.valorDiaria = valorDiaria;
	}

	public int getCapacidade() {
		return capacidade;
	}

	public void setCapacidade(int capacidade) {
		this.capacidade = capacidade;
	}

	public List<Servico> getServicosInclusos() {
		return servicosInclusos;
	}

	public void AdicionarServico(Servico servico) {
		servicosInclusos.add(servico);
	}
	
	 public boolean verificarServicoIncluso(Servico servico) {
		 
	        for (Servico s : this.getServicosInclusos()) {
	 
	            if (s.getNome().equalsIgnoreCase(servico.getNome())) {
	                return true;
	            }
	        }
	 
	        return false;
	    }
	
	public double CalcularDiaria() {
		
		double total = valorDiaria;
		
		for (Servico s : servicosInclusos) {
			total += s.getValor();
		}
		
		return total;
	}
	
	@Override
	public String toString() {
		return "\nNumero do quarto: " + numero + "\nCategoria: " + categoria + "\nvalor da diaria: R$ " + CalcularDiaria() + "\nCapacidade: " +
	capacidade + "\nServicos inclusos: " + servicosInclusos + "\nSituacao quarto: " + situacaoQuarto() + "\n";
	
	}
	
	
	
}
