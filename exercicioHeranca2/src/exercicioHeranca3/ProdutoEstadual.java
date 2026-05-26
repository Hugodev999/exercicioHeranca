package exercicioHeranca3;

public class ProdutoEstadual extends Produto {
          private double imposto;
          
         
         public ProdutoEstadual(String descricao,double valor,double imposto){
        	 super(descricao,valor);
        	 this.imposto = imposto;
         }
         
         public void calcularPreco(){
        	 preco = valor + (valor*(imposto/100));
         }
         @Override
        public void exibir(){
        	super.exibir();
        	System.out.println("imposto: "+ imposto +"%");
        }
}
