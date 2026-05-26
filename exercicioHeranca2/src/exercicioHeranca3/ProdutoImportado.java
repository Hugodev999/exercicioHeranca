package exercicioHeranca3;

public class ProdutoImportado extends ProdutoNacional {
                     private double taxaImportacao;
              public ProdutoImportado(String descricao,double valor,double imposto,double taxa,double taxaImportacao) {
            	  super(descricao,valor,imposto,taxa);
         		 this.taxaImportacao = taxaImportacao;
              }
              @Override
              public void calcularPreco() {
             	 super.calcularPreco();
             	 preco = preco +(valor*(taxaImportacao/100));
              }
              @Override
             public void exibir(){
             	super.exibir();
             	System.out.println("taxa da importacao: "+ taxaImportacao +"%");
             	
             }
}
