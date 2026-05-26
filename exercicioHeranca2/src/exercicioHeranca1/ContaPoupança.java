package exercicioHeranca1;



public class ContaPoupança extends ContaBancaria {
             
	private int diaRedimento; 
	
	public ContaPoupança(String cliente,int numeroConta,int diaRedimento){
		super(cliente,numeroConta);
		this.diaRedimento = diaRedimento;
	}
	
	public int getDiaRedimento(){
		return diaRedimento;
	}
	
	
	public void calcularNovoSaldo(){
		saldo = saldo + (saldo*(0.5/100));
	}
	public void exibirDados() {
		super.exibirDados();
		System.out.println("Dia do redimento: "+diaRedimento);
	}
}
