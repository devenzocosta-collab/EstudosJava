package cursojava.poo;

import javax.swing.JOptionPane;

public class AlunoJavaExecutavel {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		//new aluno() é uma instância (criação de objeto)
		//Aluno1 é uma referencia para o objeto aluno
		
		String nome = JOptionPane.showInputDialog("Qual o nome do aluno? ");
		
		Aluno aluno1 = new Aluno();
		
		aluno1.setNome("João");
		aluno1.setIdade(30);
		aluno1.setDataNascimento("27/12/1997");
		aluno1.setNomePai(null);
		aluno1.setNumeroCpf("12345678910");
		aluno1.setNomeMae("Marta Maria");
		aluno1.setDataMatricula("29/12/2026");
		aluno1.setNomeEscola("Roséo Landim");
		aluno1.setSerieMatriculado("5 ano");
		aluno1.setRegistroGeral("9599595995955");
		aluno1.setNota1(9);
		aluno1.setNota2(8);
		aluno1.setNota3(6);
		aluno1.setNota4(7);
		
		System.out.println("Nome do aluno é: " + aluno1.getnome());
		System.out.println("Sua idade é: " + aluno1.getIdade());
		System.out.println("Data de nascimento: " + aluno1.getDataNascimento());
		System.out.println("Nome no pai: " + aluno1.getNomePai());
		System.out.println("Número do cpf: " + aluno1.getNumeroCpf());
		System.out.println("Nome da mãe: " + aluno1.getNomeMae());
		System.out.println("Data da matricula: " + aluno1.getDataMatricula());
		System.out.println("Nome da escola: " + aluno1.getNomeEscola());
		System.out.println("Serie que está matriculado: " + aluno1.getSerieMatriculado());
		System.out.println("Registro geral: " + aluno1.getRegistroGeral()); 
		System.out.println("Média da nota: " + aluno1.getMediaNota());
		System.out.println("O aluno está: " + (aluno1.getAlunoAprovado() ? "Aprovado" : "Reprovado"));
		
		
		
		Aluno Aluno2 = new Aluno(); 
		
		Aluno Aluno3 = new Aluno(); 
		
		Aluno Aluno4 = new Aluno("Maria"); 
		
		Aluno Aluno5 = new Aluno("Enzo", 29);
	}

}
