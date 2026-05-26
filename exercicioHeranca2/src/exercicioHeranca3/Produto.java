package exercicioHeranca3;

public class Produto {
      private String descricao;
       double valor;
       double preco;
      
      public Produto(String descricao,double valor){
    	     this.descricao = descricao;
    	     this.valor = valor;
      }
      public void calcularPreco(){
     	 preco = valor ;
      }
      
     public void exibir(){
    	 System.out.println("descrição: "+ descricao);
    	 System.out.println("valor: "+ valor);   	
    	 System.out.println("preço: "+ preco);
     }
}
