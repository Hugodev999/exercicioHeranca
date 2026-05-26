package exercicioHeranca1;

import java.util.Scanner;

public class Principal {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
        double valor;
        
        ContaBancaria conta1 = new ContaBancaria("Carlos",1021);
        Scanner input = new Scanner(System.in);
        ContaPoupança conta2 = new ContaPoupança("Mario",2121,1);
        ContaEspecial conta3 = new ContaEspecial("Jose",6767,-100);
        
        conta1.exibirDados();
        conta1.getCliente();
        conta1.getNumeroConta();
        conta1.getSaldo();
      //ContaBancaria
        System.out.println("escreva o quanto que voce quer depositar na conta1:");
        valor = input.nextDouble();
        
        conta1.depositar(valor);
        conta1.exibirDados();
        
        System.out.println("escreva o quanto que voce quer sacar na conta1:");
        valor = input.nextDouble();
        
        conta1.sacar(valor);
        conta1.exibirDados();
      //ContaPoupança
        System.out.println("escreva o quanto que voce quer depositar na conta2:");
        valor = input.nextDouble();
     
        conta2.depositar(valor);
        conta2.calcularNovoSaldo();
        conta2.exibirDados();
        //ContaEspecial
        System.out.println("escreva o quanto que voce quer depositar na conta3:");
        valor = input.nextDouble();
        
        conta3.depositar(valor);
        conta3.exibirDados();
        
        System.out.println("escreva o quanto que voce quer sacar na conta3:");
        valor = input.nextDouble();
        
        conta3.sacar(valor);
        conta3.exibirDados();
	}

}
