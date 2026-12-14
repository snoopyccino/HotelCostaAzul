package Classes;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.List;

public class Reserva {
	
	private int codigoReserva;
	private Hospede hospede;
	private Quarto quarto;
	private LocalDate dataEntrada;
	private LocalDate dataSaida;
	private List<Servico> servicosContratados;
	private String status;
	
	  public Reserva(int codigoReserva, Hospede hospede, Quarto quarto,
	            LocalDate dataEntrada, LocalDate dataSaida, String status) {
	 
	        this.codigoReserva = codigoReserva;
	        this.hospede = hospede;
	        this.quarto = quarto;
	        this.dataEntrada = dataEntrada;
	        this.dataSaida = dataSaida;
	        this.status = status;
	        this.servicosContratados = new ArrayList<>();
	    }
	 
	    public int getCodigoReserva() {
	        return codigoReserva;
	    }
	 
	    public void setCodigoReserva(int codigoReserva) {
	        this.codigoReserva = codigoReserva;
	    }
	 
	    public Hospede getHospede() {
	        return hospede;
	    }
	 
	    public void setHospede(Hospede hospede) {
	        this.hospede = hospede;
	    }
	 
	    public Quarto getQuarto() {
	        return quarto;
	    }
	 
	    public void setQuarto(Quarto quarto) {
	        this.quarto = quarto;
	    }
	 
	    public LocalDate getDataEntrada() {
	        return dataEntrada;
	    }
	 
	    public void setDataEntrada(LocalDate dataEntrada) {
	        this.dataEntrada = dataEntrada;
	    }
	 
	    public LocalDate getDataSaida() {
	        return dataSaida;
	    }
	 
	    public void setDataSaida(LocalDate dataSaida) {
	        this.dataSaida = dataSaida;
	    }
	 
	    public List<Servico> getServicosContratados() {
	        return servicosContratados;
	    }
	 
	    public String getStatus() {
	        return status;
	    }
	 
	    public void setStatus(String status) {
	        this.status = status;
	    }
	 
	    public void AdicionarServico(Servico servico) {
	        servicosContratados.add(servico);
	    }
	 
	    public long CalcularDiarias() {
	        return ChronoUnit.DAYS.between(dataEntrada, dataSaida);
	    }
	 
	    public double CalcularTotal() {
	 
	        double total = quarto.CalcularDiaria() * CalcularDiarias();
	 
	        for (Servico s : servicosContratados) {
	            total += s.getValor();
	        }
	 
	        return total;
	    }
	 
	    @Override
	    public String toString() {
	        return "\nCodigo da reserva: " + codigoReserva +
	                "\nHospede: " + hospede.getNome() +
	                "\nQuarto: " + quarto.getNumero() +
	                "\nCategoria: " + quarto.getCategoria() +
	                "\nData de entrada: " + dataEntrada +
	                "\nData de saida: " + dataSaida +
	                "\nQuantidade de diarias: " + CalcularDiarias() +
	                "\nServicos contratados: " + servicosContratados +
	                "\nStatus: " + status +
	                "\nValor total: R$ " + CalcularTotal();
	    }
	}
