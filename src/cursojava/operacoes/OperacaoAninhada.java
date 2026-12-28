package cursojava.operacoes;

public class OperacaoAninhada {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		int nota1 = 9;
		int nota2 = 9;
		int nota3 = 9;
		int nota4 = 9;
		int media = 0;

		media = (nota1 + nota2 + nota3 + nota4) / 4;

		if (media >= 5) {
			if (media >= 7) {
				if (media > 9) {
					System.out.println("Aluno esta aprovado direto - Parabéns " + media);
				}
				System.out.println("Aluno está aprovado direto " + media);
			} else {
				System.out.println("Aluno está em recuperação " + media);
			}
		} else {
			System.out.println("Aluno reprovado direto " + media);
		}
	}

}
