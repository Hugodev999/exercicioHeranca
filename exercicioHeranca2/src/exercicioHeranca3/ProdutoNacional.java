package exercicioHeranca3;

public class ProdutoNacional extends ProdutoEstadual {
             private double taxa;
             public ProdutoNacional(String descricao,double valor,double imposto,double taxa) {
            		 super(descricao,valor,imposto);
            		 this.taxa = taxa;
             }
             @Override
             public void calcularPreco() {
            	 super.calcularPreco();
            	 preco = preco +(valor*(taxa/100));
             }
             @Override
            public void exibir(){
            	super.exibir();
            	System.out.println("taxa: "+ taxa +"%");
            	
            }
}
