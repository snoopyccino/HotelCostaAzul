package Classes;
 
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;
 
public class Hotel {
 private int id = 0;
    private final Scanner ler = new Scanner(System.in);
 
    private List<Hospede> listaHospedes;
    private List<Quarto> listaQuartos;
    private List<Servico> listaServicos;
    private List<Reserva> listaReservas;
 
    public Hotel() {
 
        listaHospedes = new ArrayList<>();
        listaQuartos = new ArrayList<>();
        listaServicos = new ArrayList<>();
        listaReservas = new ArrayList<>();
        
        
        
        listaServicos.add(new Servico(
                "Cafe da manha", "Cafe da manha incluso", 20.00));
 
        listaServicos.add(new Servico(
                "Estacionamento", "Vaga de estacionamento", 30.00));
 
        listaServicos.add(new Servico(
                "Transporte", "Transporte para o hospede", 50.00));
        
        Servico cafe = BuscarServico("Cafe da manha");
        Servico estacionamento = BuscarServico("Estacionamento");
        Servico transporte = BuscarServico("Transporte");
 
        listaQuartos.add(new QuartoStandard(101, cafe, false));
        listaQuartos.add(new QuartoStandard(102, cafe, true));
 
        listaQuartos.add(new QuartoLuxo(201, cafe, estacionamento, false));
        listaQuartos.add(new QuartoLuxo(202, cafe, estacionamento, true));
 
        listaQuartos.add(new Suite(301, cafe, estacionamento, transporte, false));
 
    }
 
    private String lerTexto() {
 
        String texto;
 
        while (true) {
 
            texto = ler.nextLine().trim();
 
            if (!texto.isEmpty()) {
                return texto;
            }
 
            System.out.println("Campo obrigatorio. Digite novamente:");
        }
    }
 
    private String LerTelefone() {
 
        String telefone;
 
        while (true) {
 
            telefone = ler.nextLine().replaceAll("[^0-9]", "");
 
            if (telefone.length() == 11) {
 
                telefone = telefone.replaceFirst(
                        "(\\d{2})(\\d{5})(\\d{4})","($1) $2-$3");
 
                return telefone;
            }
 
            System.out.println("Telefone invalido. Digite os 11 numeros:");
        }
    }
 
    private String lerEFormatarCpf() {
 
        String cpf;
 
        while (true) {
 
            cpf = ler.nextLine().replaceAll("[^0-9]", "");
 
            if (cpf.length() == 11) {
 
                cpf = cpf.replaceFirst(
                        "(\\d{3})(\\d{3})(\\d{3})(\\d{2})","$1.$2.$3-$4");
 
                return cpf;
            }
 
            System.out.println("CPF invalido. Digite os 11 numeros:");
        }
    }
 
    private int lerInteiro() {
 
        while (!ler.hasNextInt()) {
 
            System.out.println("Digite um numero valido:");
            ler.nextLine();
        }
 
        int numero = ler.nextInt();
        ler.nextLine();
 
        return numero;
    }
 
    private LocalDate lerData() {
 
        while (true) {
 
            try {
 
                System.out.println("Digite a data no formato AAAA-MM-DD:");
                return LocalDate.parse(lerTexto());
 
            } catch (DateTimeParseException e) {
 
                System.out.println("Data invalida. Tente novamente.");
            }
        }
    }
 
    private Servico BuscarServico(String nome) {
 
        for (Servico s : listaServicos) {
 
            if (s.getNome().equalsIgnoreCase(nome)) {
                return s;
            }
        }
 
        return null;
    }
 
    private Hospede BuscarHospede(int id) {
 
        for (Hospede h : listaHospedes) {
 
            if (h.getId() == id) {
                return h;
            }
        }
 
        return null;
    }
 
    private Quarto BuscarQuarto(int numero) {
 
        for (Quarto q : listaQuartos) {
 
            if (q.getNumero() == numero) {
                return q;
            }
        }
 
        return null;
    }
 
   
 
    private boolean VerificarServicoContratado(Reserva reserva, Servico servico) {
 
        for (Servico s : reserva.getServicosContratados()) {
 
            if (s.getNome().equalsIgnoreCase(servico.getNome())) {
                return true;
            }
        }
 
        return false;
    }
 
    private boolean VerificarDisponibilidade(Quarto quarto) {
 
        for (Reserva r : listaReservas) {
 
            if (!r.getQuarto().isOcupado()) {
            	return true;
                }
            }
        return false;
    }
 
    public void CadastrarHospede() {
 
        System.out.println("\n===== CADASTRO DE HOSPEDE =====");
 
        System.out.println("Digite o nome:");
        String nome = lerTexto();
 
        System.out.println("Digite o CPF:");
        String cpf = lerEFormatarCpf();
        
        System.out.println("Digite o ID:");
        id++;
 
        if (BuscarHospede(id) != null) {
 
            System.out.println("Ja existe um hospede cadastrado com esse ID.");
            return;
        }
 
        System.out.println("Digite o telefone:");
        String telefone = LerTelefone();
 
        System.out.println("Quantidade de pessoas:");
        int quantidade = lerInteiro();
 
        if (quantidade <= 0) {
 
            System.out.println("Quantidade de pessoas invalida.");
            return;
        }
 
        System.out.println("\nTipo de hospede:");
        System.out.println("1 - Turista");
        System.out.println("2 - Profissional");
        System.out.println("3 - Familia");
 
        int opcao = lerInteiro();
 
        Hospede h1 = null;
 
        switch (opcao) {
 
            case 1:
 
                System.out.println("Digite o destino:");
                String destino = lerTexto();
 
                h1 = new Turista(nome, cpf, telefone, quantidade, destino, id);
                break;
 
            case 2:
 
                System.out.println("Digite o nome da empresa:");
                String empresa = lerTexto();
 
                h1 = new Profissional(nome, cpf, telefone, quantidade, empresa, id);
                break;
 
            case 3:
 
                h1 = new Hospede(nome, cpf, telefone, quantidade, id);
                break;
 
            default:
 
                System.out.println("Opcao invalida.");
                return;
        }
 
        listaHospedes.add(h1);
 
        System.out.println("\nHospede cadastrado com sucesso!");
    }
 
    public void ExibirHospedes() {
 
        System.out.println("\n===== HOSPEDES CADASTRADOS =====");
 
        if (listaHospedes.isEmpty()) {
 
            System.out.println("Nenhum hospede cadastrado.");
            return;
        }
 
        for (Hospede h : listaHospedes) {
 
            System.out.println(h);
            System.out.println("----------------------");
        }
    }
 
    public void ExibirQuartos() {
 
        System.out.println("\n===== QUARTOS DO HOTEL =====");
 
        for (Quarto q : listaQuartos) {
 
            System.out.println(q);
            System.out.println("----------------------");
        }
    }
 
    public void ExibirServicos() {
 
        System.out.println("\n===== SERVICOS DO HOTEL =====");
 
        for (Servico s : listaServicos) {
 
            System.out.println(s);
            System.out.println("----------------------");
        }
    }
 
    public void RealizarReserva() {
 
        System.out.println("\n===== REALIZAR RESERVA =====");
 
        System.out.println("Digite ID do hospede:");
        int id = lerInteiro();
        Hospede hospede = BuscarHospede(id);
 
        if (hospede == null) {
            System.out.println("Hospede nao encontrado.");
            return;
        }
 
        System.out.println("Digite o numero do quarto:");
        int numero = lerInteiro();
        Quarto quarto = BuscarQuarto(numero);
 
        if (quarto == null) {
            System.out.println("Quarto nao encontrado.");
            return;
        }

        if (hospede.getQuantidadePessoas() > quarto.getCapacidade()) { 
            System.out.println("A quantidade de pessoas ultrapassa a capacidade do quarto.");
            return;
        }
 
        System.out.println("Data de entrada:");
        LocalDate entrada = lerData();
 
        System.out.println("Data de saida:");
        LocalDate saida = lerData();
 
        if (!saida.isAfter(entrada)) {
            System.out.println("A data de saida deve ser posterior a entrada.");
            return;
        }
 
        if (VerificarDisponibilidade(quarto)) {
            System.out.println("Quarto indisponivel para esse periodo.");
            return;
        }
 
        int codigo = listaReservas.size() + 1;
        quarto.setOcupado(false);
        Reserva reserva = new Reserva(codigo, hospede, quarto, entrada, saida);
 System.out.println();
 
        ExibirServicos();
 
        System.out.println("Deseja contratar algum servico adicional?");
        System.out.println("1 - Sim");
        System.out.println("2 - Nao");
 
        int opcao = lerInteiro();
 
        while (opcao == 1) {
 
            System.out.println("Digite o nome do servico:");
            String nomeServico = lerTexto();
 
            Servico servico = BuscarServico(nomeServico);
 
            if (servico == null) {
 
                System.out.println("Servico nao encontrado.");
 
            } else if (quarto.verificarServicoIncluso(servico)) {
 
                System.out.println("Esse servico ja esta incluso no quarto.");
 
            } else if (VerificarServicoContratado(reserva, servico)) {
 
                System.out.println("Esse servico ja foi contratado.");
 
            } else {
 
                reserva.AdicionarServico(servico);
                System.out.println("Servico adicionado com sucesso.");
            }
 
            System.out.println("\nDeseja contratar outro servico?");
            System.out.println("1 - Sim");
            System.out.println("2 - Nao");
 
            opcao = lerInteiro();
        }
 
        listaReservas.add(reserva);
 
        System.out.println("\nReserva realizada com sucesso!");
        System.out.println(reserva);
    }
 
    public void ExibirReservas() {
 
        System.out.println("\n===== RESERVAS REALIZADAS =====");
 
        if (listaReservas.isEmpty()) {
 
            System.out.println("Nenhuma reserva cadastrada.");
            return;
        }
 
        for (Reserva r : listaReservas) {
 
            System.out.println(r);
            System.out.println("----------------------");
        }
    }
 
    public void InicializarSistema() {
 
        int opcao;
 
        do {
 
            System.out.println("\n===== HOTEL COSTA AZUL =====");
            System.out.println("1 - Cadastrar Hospede");
            System.out.println("2 - Exibir Hospedes");
            System.out.println("3 - Exibir Quartos");
            System.out.println("4 - Exibir Servicos");
            System.out.println("5 - Realizar Reserva");
            System.out.println("6 - Exibir Reservas");
            System.out.println("0 - Sair");
 
            System.out.println("\nEscolha uma opcao:");
            opcao = lerInteiro();
 
            switch (opcao) {
 
                case 1:
                    CadastrarHospede();
                    break;
 
                case 2:
                    ExibirHospedes();
                    break;
 
                case 3:
                    ExibirQuartos();
                    break;
 
                case 4:
                    ExibirServicos();
                    break;
 
                case 5:
                	for(Hospede h : listaHospedes) {
                		System.out.println("Hospede: " + h.getNome() + "\nID:" + h.getId());
                	}
                    RealizarReserva();
                    break;
 
                case 6:
                    ExibirReservas();
                    break;
 
                case 0:
                    System.out.println("Sistema encerrado.");
                    break;
 
                default:
                    System.out.println("Opcao invalida.");
            }
 
        } while (opcao != 0);
    }
}
