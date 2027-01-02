package cursojava.poo;

import java.io.ObjectInputStream.GetField;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

import javax.swing.JOptionPane;

import cursojava.constantes.StatusAluno;

public class AlunoJavaExecutavel {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		
		String login = JOptionPane.showInputDialog("Informe o login");
		String senha = JOptionPane.showInputDialog("Informe a senha");
		
		if (login.equalsIgnoreCase("admin") && 
		senha.equalsIgnoreCase("admin")) {
		
		List<Aluno> alunos = new ArrayList<Aluno>();
		
		/* é uma lista que dentro dela temos uma chave que identifica uma sequencia de valores tambem*/
		HashMap<String, List<Aluno>> maps = new HashMap<String, List<Aluno>>();
		
		
		for (int qtd = 1; qtd <= 5; qtd++) {

			// new aluno() é uma instância (criação de objeto)
			// Aluno1 é uma referencia para o objeto aluno

			String nome = JOptionPane.showInputDialog("Qual o nome do aluno " + qtd + "? ");
			
			  /*String idade = JOptionPane.showInputDialog("Qual a sua idade? "); String
			  dataNascimento = JOptionPane.showInputDialog("Data de nascimento? "); String
			  pai = JOptionPane.showInputDialog("Nome do pai? "); String cpf =
			  JOptionPane.showInputDialog("Número de cpf? "); String mae =
			  JOptionPane.showInputDialog("Nome da mãe? "); String matricula =
			  JOptionPane.showInputDialog("Data da matricula? "); String escola =
			  JOptionPane.showInputDialog("Nome da escola? "); String serie =
			  JOptionPane.showInputDialog("Serie atual? "); String rg =
			  JOptionPane.showInputDialog("Registro geral? ");*/
			 

			Aluno aluno1 = new Aluno();

			aluno1.setNome(nome);
		
			  /*aluno1.setIdade(Integer.valueOf(idade));
			  aluno1.setDataNascimento(dataNascimento); 
			  aluno1.setNomePai(pai);
			  aluno1.setNumeroCpf(cpf); 
			  aluno1.setNomeMae(mae);
			  aluno1.setDataMatricula(matricula); 
			  aluno1.setNomeEscola(escola);
			  aluno1.setSerieMatriculado(serie); 
			  aluno1.setRegistroGeral(rg);*/
			 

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

			
			  /*System.out.println("Nome do aluno é: " + aluno1.getnome());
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
			  (aluno1.getAlunoAprovado() ? "Aprovado" : "Reprovado"));*/
			 

			alunos.add(aluno1);

		}

		maps.put(StatusAluno.APROVADO, new ArrayList<Aluno>());
		maps.put(StatusAluno.RECUPERACAO, new ArrayList<Aluno>());
		maps.put(StatusAluno.REPROVADO, new ArrayList<Aluno>());
		
		
		for (Aluno aluno : alunos) {
			
			if (aluno.getAlunoAprovado2().equalsIgnoreCase(StatusAluno.APROVADO)) {
				maps.get(StatusAluno.APROVADO).add(aluno);	
			}else if 
				(aluno.getAlunoAprovado2().equalsIgnoreCase(StatusAluno.RECUPERACAO)) {
				maps.get(StatusAluno.RECUPERACAO).add(aluno);
				
			}else if (aluno.getAlunoAprovado2().equalsIgnoreCase(StatusAluno.REPROVADO)){ 	
				maps.get(StatusAluno.REPROVADO).add(aluno);	
			}
		}
		
		System.out.println("-----------------------Lista de aprovados------------------------------");
		
		for (Aluno aluno : maps.get(StatusAluno.APROVADO)) {
			System.out.println("Nome = " + aluno.getNome() + " Resultado = " + aluno.getAlunoAprovado2() + " Nota = " + aluno.getMediaNota());
			
		}
		
        System.out.println("-----------------------Lista de Recuperação------------------------------");
		
		for (Aluno aluno : maps.get(StatusAluno.RECUPERACAO)) {
			System.out.println(" Resultado = " + aluno.getAlunoAprovado2() + " Nota = " + aluno.getMediaNota());
			
		}
		
        System.out.println("-----------------------Lista de Reprovados------------------------------");
		
		for (Aluno aluno : maps.get(StatusAluno.REPROVADO)) {
			System.out.println(" Resultado = " + aluno.getAlunoAprovado2() + " Nota = " + aluno.getMediaNota());
			
		}
	
		}	
		
	}	
		
	}
