package cursojava.operacoes;

public class AulaIfElse {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		int nota1 = 5;
		int nota2 = 9;
		int nota3 = 6;
		int nota4 = 9;
		int media = 0;

		media = (nota1 + nota2 + nota3 + nota4) / 4;

		if (media >= 7) {
			 System.out.println("Aluno aprovado! " + media);
		} else if (media >= 4 && media < 7) {
			 System.out.println("Aluno em recuperação! " + media);
		} else {
			 System.out.println("Aluno reprovado! " + media);
		}

	}

}
