package exercicioHeranca1;

public class ContaEspecial extends ContaBancaria {
                
	private double limite;
	
	
	public  ContaEspecial(String cliente,int numeroConta,double limite) {
		super(cliente,numeroConta);
		this.limite = limite;
		
	}
	public double getLimite() {
		return limite;
}
	public void sacar(double valor) {
	    if(valor <= (saldo-(limite)) && valor >= 0) {
	    	saldo = saldo - valor;
	    	System.out.println("saque realizado");
	    }else {
	    	System.out.println("saque nao permitido");
	    }
	}
}