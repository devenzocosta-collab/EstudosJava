package cursojava.poo;

import javax.swing.JOptionPane;

public class AlunoJavaExecutavel {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		//new aluno() é uma instância (criação de objeto)
		//Aluno1 é uma referencia para o objeto aluno
		
		String nome = JOptionPane.showInputDialog("Qual o nome do aluno? ");
		String idade = JOptionPane.showInputDialog("Qual a sua idade? ");
		String dataNascimento = JOptionPane.showInputDialog("Data de nascimento? ");
		String pai = JOptionPane.showInputDialog("Nome do pai? ");
		String cpf = JOptionPane.showInputDialog("Número de cpf? ");
		String mae = JOptionPane.showInputDialog("Nome da mãe? ");
		String matricula = JOptionPane.showInputDialog("Data da matricula? ");
		String escola = JOptionPane.showInputDialog("Nome da escola? ");
		String serie = JOptionPane.showInputDialog("Serie atual? ");
		String rg = JOptionPane.showInputDialog("Registro geral? ");
		
		Aluno aluno1 = new Aluno();
		
		aluno1.setNome(nome);
		aluno1.setIdade(Integer.valueOf(idade));
		aluno1.setDataNascimento(dataNascimento);
		aluno1.setNomePai(pai);
		aluno1.setNumeroCpf(cpf);
		aluno1.setNomeMae(mae);
		aluno1.setDataMatricula(matricula);
		aluno1.setNomeEscola(escola);
		aluno1.setSerieMatriculado(serie);
		aluno1.setRegistroGeral(rg);
		
		Disciplina disciplina1 = new Disciplina();
		disciplina1.setDisciplina("Banco de dados");
		disciplina1.setNota(9);
		
		aluno1.getDisciplinas().add(disciplina1);
		
		Disciplina disciplina2 = new Disciplina();
		disciplina2.setDisciplina("HTML");
		disciplina2.setNota(8);
		
		aluno1.getDisciplinas().add(disciplina2);
		
		Disciplina disciplina3 = new Disciplina();
		disciplina3.setDisciplina("JAVA");
		disciplina3.setNota(8);
		
		aluno1.getDisciplinas().add(disciplina3);
		
		Disciplina disciplina4 = new Disciplina();
		disciplina4.setDisciplina("CSS");
		disciplina4.setNota(8);
		
		aluno1.getDisciplinas().add(disciplina4);
		
		
		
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
		
		System.out.println(aluno1.toString());
		System.out.println("Média do aluno: " + aluno1.getMediaNota());
		System.out.println("Resuldado do aluno: " + aluno1.getAlunoAprovado());
		
	
}

}
