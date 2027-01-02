package cursojava.principioresponsabilidade;

public class ContaTeste {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		ContaBancaria bancaria = new ContaBancaria();
		bancaria.setDescricao("Conta bancária do Enzo");
		
		System.out.println(bancaria);
		
		bancaria.diminui100reais();
		System.out.println(bancaria);
		
		bancaria.diminui100reais();
		System.out.println(bancaria);
		
		bancaria.soma100reais();
		System.out.println(bancaria);
		
		bancaria.deposito(1000);
		System.out.println(bancaria);
		
		bancaria.sacarDinheiro(700);
		System.out.println(bancaria);
	}

}
