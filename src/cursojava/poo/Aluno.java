package cursojava.poo;

public class Aluno {

	//Atributos dos Alunos 
		private String nome;
		private int idade;
		private String dataNascimento;
		private String numeroCpf;
		private String nomePai;
		private String nomeMae;
		private String dataMatricula;
		private String registroGeral;
		private String nomeEscola;
		private String serieMatriculado;

		public Aluno() {
			
		}
		
		public Aluno (String nomePadrão) {
			nome = nomePadrão;
		}
		
		public Aluno (String nomePadrão, int idadePadrão) {
			nome = nomePadrão;
			idade = idadePadrão;	
		}
	
		//Métodos SETTERS e GETTERS do objeto
		//SET é para receber ou adicionar dados para os atributos
		//GET é para resgatar ou obter o valor do atributo
		
		//Recebe dados 
		public void setNome(String nome) {
			this.nome = nome; 
		}
		
		public String getnome() {
			return nome;
		}
}
