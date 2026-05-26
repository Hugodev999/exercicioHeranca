package exercicioHeranca2;

public class PecaImportada extends Peca {
          private float taxaImportacao;
          private float taxaFrete;
	     private float precoFinal;
	
	public PecaImportada(String nome,float custo,float lucro,float taxaImportacao,float taxaFrete){
		super(nome, custo, lucro);
		this.taxaImportacao = taxaImportacao;
		this.taxaFrete = taxaFrete;
	}
	@Override
	public void calcularPreco(){
		super.calcularPreco();
		precoFinal = preco + taxaImportacao + taxaFrete;
		
	}
	@Override
	public void exibir() {
		super.exibir();
		System.out.println("taxa de importaçao: " + taxaImportacao);
		System.out.println("taxa do frete: "+ taxaFrete);
		System.out.println("preço final: "+ precoFinal);
		
	}
}
