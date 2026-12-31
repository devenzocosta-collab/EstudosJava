package cursojava.poo;

import java.io.ObjectInputStream.GetField;
import java.util.ArrayList;
import java.util.List;

import javax.swing.JOptionPane;

public class AlunoJavaExecutavel {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		List<Aluno> alunos = new ArrayList<Aluno>();

		for (int qtd = 1; qtd <= 2; qtd++) {

			// new aluno() é uma instância (criação de objeto)
			// Aluno1 é uma referencia para o objeto aluno

			String nome = JOptionPane.showInputDialog("Qual o nome do aluno " + qtd + "? ");
			
			  String idade = JOptionPane.showInputDialog("Qual a sua idade? "); String
			  dataNascimento = JOptionPane.showInputDialog("Data de nascimento? "); String
			  pai = JOptionPane.showInputDialog("Nome do pai? "); String cpf =
			  JOptionPane.showInputDialog("Número de cpf? "); String mae =
			  JOptionPane.showInputDialog("Nome da mãe? "); String matricula =
			  JOptionPane.showInputDialog("Data da matricula? "); String escola =
			  JOptionPane.showInputDialog("Nome da escola? "); String serie =
			  JOptionPane.showInputDialog("Serie atual? "); String rg =
			  JOptionPane.showInputDialog("Registro geral? ");
			 

			Aluno aluno1 = new Aluno();

			aluno1.setNome(nome);
			
			  aluno1.setIdade(Integer.valueOf(idade));
			  aluno1.setDataNascimento(dataNascimento); aluno1.setNomePai(pai);
			  aluno1.setNumeroCpf(cpf); aluno1.setNomeMae(mae);
			  aluno1.setDataMatricula(matricula); aluno1.setNomeEscola(escola);
			  aluno1.setSerieMatriculado(serie); aluno1.setRegistroGeral(rg);
			 

			for (int pos = 1; pos <= 1; pos++) {
				String nomeDisciplina = JOptionPane.showInputDialog("Nome da disciplina" + pos + "?");
				String notaDisciplina = JOptionPane.showInputDialog("Nota da disciplina" + pos + "?");

				Disciplina disciplina = new Disciplina();
				disciplina.setDisciplina(nomeDisciplina);
				disciplina.setNota(Double.valueOf(notaDisciplina));

				aluno1.getDisciplinas().add(disciplina);

			}

			int escolha = JOptionPane.showConfirmDialog(null, "Deseja remover alguma disciplina? ");

			if (escolha == 0) { // opção SIM é zero

				int continuarRemover = 0;
				int posicao = 1;

				while (continuarRemover == 0) {
					String disciplinaRemover = JOptionPane
							.showInputDialog("Qual a disciplina deseja remover? 1,2,3 ou 4 ? ");
					aluno1.getDisciplinas().remove(Integer.valueOf(disciplinaRemover).intValue() - posicao);
					posicao++;
					continuarRemover = JOptionPane.showConfirmDialog(null, "Continuar a remover? ");
				}

			}

			
			  System.out.println("Nome do aluno é: " + aluno1.getnome());
			  System.out.println("Sua idade é: " + aluno1.getIdade());
			  System.out.println("Data de nascimento: " + aluno1.getDataNascimento());
			  System.out.println("Nome no pai: " + aluno1.getNomePai());
			  System.out.println("Número do cpf: " + aluno1.getNumeroCpf());
			  System.out.println("Nome da mãe: " + aluno1.getNomeMae());
			  System.out.println("Data da matricula: " + aluno1.getDataMatricula());
			  System.out.println("Nome da escola: " + aluno1.getNomeEscola());
			  System.out.println("Serie que está matriculado: " +
			  aluno1.getSerieMatriculado()); System.out.println("Registro geral: " +
			  aluno1.getRegistroGeral()); System.out.println("Média da nota: " +
			  aluno1.getMediaNota()); System.out.println("O aluno está: " +
			  (aluno1.getAlunoAprovado() ? "Aprovado" : "Reprovado"));
			 

			alunos.add(aluno1);

		}

		
		  for (Aluno aluno : alunos) {
		  
		  if (aluno.getnome().equalsIgnoreCase("Enzo")) { alunos.remove(aluno); break;
		  } else { System.out.println(aluno.toString());
		  System.out.println("Média do aluno: " + aluno.getMediaNota());
		  System.out.println("Resuldado do aluno: " + aluno.getAlunoAprovado2());
		  System.out.println("-------------------------------------------------"); }
		  
		  }
		  
		  for (Aluno aluno : alunos) {
		  System.out.println("Alunos que sobraram na lista");
		  System.out.println(aluno.getnome()); System.out.println("Suas matérias são");
		  
		  for (Disciplina disciplina : aluno.getDisciplinas()) {
		  System.out.println(disciplina.getDisciplina());
		  
		  }
		  
		  }
		 

		for (int pos = 0; pos < alunos.size(); pos++) {

			Aluno aluno = alunos.get(pos);
			
			if(aluno.getNome().equalsIgnoreCase("Enzo")) {
				Aluno trocar = new Aluno();
				trocar.setNome("Aluno foi trocado");
				
				Disciplina disc = new Disciplina();
				disc.setDisciplina("Geografia");
				disc.setNota(9);
				
				trocar.getDisciplinas().add(disc);
				
				alunos.set(pos, trocar);
				aluno = alunos.get(pos);
				
				
			}

			System.out.println(" Aluno = " + aluno.getNome());
			System.out.println(" A média é = " + aluno.getMediaNota());
			System.out.println(" O resultado = " + aluno.getAlunoAprovado2());
			System.out.println("--------------------------------------------");

			for (Disciplina disciplina : aluno.getDisciplinas()) {
				System.out.println(" Disciplina = " + disciplina.getDisciplina() + " E nota = " + disciplina.getNota());

			}

		}

	}

}
