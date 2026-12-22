package orientacao1;
import java.util.ArrayList;
import java.util.Scanner;
abstract class OrdemServico{
	private int numeroOs;
	private String nomeClientes;
	private String descricaoProblema;
	private double valorBase;
	
	public OrdemServico(String nomeCliente,String descricaoProblema,double valorBase,int numeroOs) {
		this.nomeClientes = nomeCliente;
		this.descricaoProblema = descricaoProblema;
		this.setValorBase(valorBase);
		this.numeroOs = numeroOs;
	}
	public String getNomeClientes() {
		return nomeClientes;
	}
	public String getDescricaoProblema() {
		return descricaoProblema;
	}
	public double getValorBase() {
		return valorBase;
	}
	public void setValorBase(double valorBase) {
		if(valorBase>=0) {
			this.valorBase = valorBase;
		}
		else {
			System.out.printf("Valor Base não pode ser negativo. Mantido valor anterior.");
		}
	}
	public int getNumeroOs() {
		return numeroOs;
	}
	public double calcularValorFinal() {
		return this.valorBase;
	}
	public void exibirResumo() {
		System.out.printf("Nome do Cliente: %s || Descriçao do problema: %s %n Numero de controle: %d || Valor base: %.2f || Valor total: %.2f%n",getNomeClientes(),getDescricaoProblema(),getNumeroOs(),getValorBase(),calcularValorFinal());
	}
	
}
class servicoPadrao extends OrdemServico{
	private double descontoFidelidade = 0.10;
	
	public servicoPadrao(String nomeClientes,String descricaoProblema,double valorBase,int numeroOs) {
		super(nomeClientes,descricaoProblema,valorBase,numeroOs);
	}
	@Override
	public double calcularValorFinal() {
		return getValorBase() - (getValorBase() * descontoFidelidade);
	}
}
class servicoUrgente extends OrdemServico{
	private double taxaEmergencia = 50.00;
	
	public servicoUrgente(String nomeClientes,String descricaoProblema,double valorBase,int numeroOs ) {
		super(nomeClientes,descricaoProblema,valorBase,numeroOs);
		
	}
	@Override
	public double calcularValorFinal() {
		return getValorBase()+taxaEmergencia;
	}
}
public class Servico_Assistencia {

	public static void main(String[] args) {
		Scanner leia = new Scanner(System.in);
		ArrayList<OrdemServico> Lista = new ArrayList<>();
		int contador = 0;
		while(contador != 5) {
			
			System.out.printf("*Digite 1 para cadastrar um serviço padrao. %n *Digite 2 para cadastrar um serviço urgente. %n *Digite 3 para uma lista de todas ordens de serviços. %n *Digite 4 para ver o total da fatura. %n *Digite 5 para sair.");
		    contador = leia.nextInt();
		    leia.nextLine();
		    if(contador == 1) {
		    	System.out.printf("Digite o nome do cliente: ");
		    	String nomeCliente = leia.nextLine();
		    	
		    	System.out.printf("Descreva o problema:");
		    	String descricaoproblema = leia.nextLine();
		    	
		    	System.out.printf("Digite o valor base:");
		    	double valorBase = leia.nextDouble();
		    	
		    	System.out.printf("Digite o numero de cadastro do item:");
		    	int numeroOs = leia.nextInt();
		    	
		    	servicoPadrao meuPadrao = new servicoPadrao(nomeCliente,descricaoproblema,valorBase,numeroOs);
		    	Lista.add(meuPadrao);
		    	  System.out.printf("Serviço padrão cadastrado com sucesso!");
		    	
		    }
		    else if(contador == 2) {
		    	System.out.printf("Digite o nome do cliente: ");
		    	String nomeCliente = leia.nextLine();
		    	
		    	System.out.printf("Descreva o problema:");
		    	String descricaoproblema = leia.nextLine();
		    	
		    	System.out.printf("Digite o valor base:");
		    	double valorBase = leia.nextDouble();
		    	
		    	System.out.printf("Digite o numero de cadastro do item:");
		    	int numeroOs = leia.nextInt();
		    	
		    	servicoUrgente meuUrgente = new servicoUrgente(nomeCliente,descricaoproblema,valorBase,numeroOs);
		    	Lista.add(meuUrgente);
		    	  System.out.printf("Serviço Urgente cadastrado com sucesso!");

		    }
		    else if(contador == 3) {
		    	for(int i = 0;i<Lista.size();i++) {
		    		Lista.get(i).exibirResumo();
		    	}
		    	
		    }
		    else if(contador == 4) {
	    		double faturamentoTotal = 0.0;
	    		
	    		for(int i = 0;i<Lista.size();i++) {
	    			faturamentoTotal += Lista.get(i).calcularValorFinal();
	    		}
	    		System.out.printf("Faturamento Total da Oficina: R$ %.2f %n", faturamentoTotal );
	    	}
		}

	}

}
