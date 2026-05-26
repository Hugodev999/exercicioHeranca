package exercicioHeranca3;

public class Principal {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
              Produto produto1 = new Produto("cabo tipo c",100);
              ProdutoEstadual produto2 = new ProdutoEstadual("carregador tipo c do nokia",100,10);
              ProdutoNacional produto3 = new ProdutoNacional("carregador tipo c da samsung",100,10,5);
              ProdutoImportado produto4 = new ProdutoImportado("carregador tipo c do iPhone ",100,10,5,5);
              
              produto1.calcularPreco();
              produto1.exibir();
              
              produto2.calcularPreco();
              produto2.exibir();
              
              produto3.calcularPreco();
              produto3.exibir();
              
              produto4.calcularPreco();
              produto4.exibir();
	}

}
