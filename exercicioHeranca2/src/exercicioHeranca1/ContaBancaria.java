package exercicioHeranca1;
//exercicio numero um

public class ContaBancaria {
	
	private String cliente;
	private int numeroConta;
    double saldo;
	
	public  ContaBancaria(String cliente,int numeroConta) {
		this.cliente = cliente;
		this.numeroConta = numeroConta;
		this.saldo = 0.0;
	}
	public void setClinte(String cliente) {
		if(cliente !=null && !cliente.isEmpty()) {
			this.cliente = cliente;
		}else {
			System.out.println("nome invalido");
		}
	}
   public int getNumeroConta() {
	   return numeroConta;
   }
   public Double getSaldo() {
	   return saldo;
   }
   public String getCliente() {
	   return cliente;
   }
   public void depositar(double valor) {
	   if(valor > 0) {
		   System.out.println("valor depositado com sucesso");
		   saldo = valor + saldo;
	   }else {
		   System.out.println("valor invalido");
	   }
   }
   public void sacar(double valor) {
	   if(valor <= saldo && valor > 0) {
		   System.out.println("valor sacado com sucesso");
		   saldo = saldo - valor;
	   }else {
		   System.out.println("valor invalido");
	   }
   }
   public void exibirDados() {
	   System.out.println("Nome do cliente: "+ cliente);
	   System.out.println("Numero da Conta: "+ numeroConta);
	   System.out.println("Saldo atual: "+ saldo);
   }
	
}

