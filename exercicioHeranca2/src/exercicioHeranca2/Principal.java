package exercicioHeranca2;

public class Principal {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Peca peca1 = new Peca("fio de cobre",10,2);
        PecaImportada peca2 = new PecaImportada("Bateria 220v",10 ,2 ,2 ,2);
        
        peca1.calcularPreco();
        peca1.getCusto();
        peca1.getLucro();
        peca1.getNome();
        peca1.getPreco();
        peca1.exibir();
        
        peca2.calcularPreco();
        peca2.getCusto();
        peca2.getLucro();
        peca2.getNome();
        peca2.getPreco();
        peca2.exibir();
        
	}
	

}
