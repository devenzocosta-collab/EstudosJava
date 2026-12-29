package cursojava.poo;

import javax.swing.JOptionPane;

public class EqualseHashCode {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Aluno aluno1 = new Aluno();
		aluno1.setNome("Enzo");
		aluno1.setNumeroCpf("1234");
		
		Aluno aluno2 = new Aluno();
		aluno2.setNome("Enzo");
		aluno2.setNumeroCpf("12345");
		
		if (aluno1.equals(aluno2)) {
			System.out.println("Alunos são iguais");
		}else {
			System.out.println("Alunos não são iguais");
		}
	}

}
