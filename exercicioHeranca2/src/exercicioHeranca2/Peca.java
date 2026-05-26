package exercicioHeranca2;

public class Peca {
    private String nome;
    private float custo;
    private float lucro;
    float preco;
    
    public Peca(String nome,float custo,float lucro){
    	this.nome = nome;
    	this.custo = custo;
    	this.lucro = lucro;
    }
    
    public float getCusto(){
    	return custo;
    }
    
    public String getNome(){
    	return nome;
    }
    
    public float getLucro(){
    	return lucro;
    }
    
    public void calcularPreco() {
        preco = lucro + custo;
    }
    
    public float getPreco(){
    	return preco;
    }
    
    public void exibir() {
    	System.out.println("nome da peca: "+nome);
    	System.out.println("lucro: "+lucro);
    	System.out.println("custo: "+custo);
    	System.out.println("preco: "+preco);
    }
    
}
