package cursojava.executavel;

public class PrimeiraClasseJava {
    
	//main é um método auto executavél em java
	public static void main(String[] args) {
		
	double nota1 = 9;
	double nota2 = 9;
	double nota3 = 7;
	double nota4 = 5;
	double mediaFinal = (nota1 + nota2 + nota3 + nota4)/4;
	
	System.out.println("Média das notas = " + (nota1 + nota2 + nota3 + nota4)/4);
	
	char pessoaFeminino = 'F';
	
	if (pessoaFeminino == 'M') {
		System.out.println("Feminino");
	}else {
		System.out.println("Masculino");
	}
    		
	String nome = "Enzo Costa";
	String cpf = "12345678910";
	String endereco = "Rua 10, n 400. Bairro Juci.";
	String telefone = "85999999999";		
	

	
	String saida =  "Meu nome é: " + nome 
		 + " e o cpf: " + cpf 
		 + " Meu endereço é: " + endereco 
		 + " Meu telefone: " + telefone;
		 
		 System.out.println(saida);
	}
}
