package cursojava.operacoes;

import javax.swing.JOptionPane;

public class EntradaDados2 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		String carros = JOptionPane.showInputDialog("Informe a quantidade de carros");
		String pessoas = JOptionPane.showInputDialog("Informe a quantidade de pessoas");

		double carroNumero = Double.parseDouble(carros);
		double pessoaNumero = Double.parseDouble(pessoas);
		int divisao = (int) (carroNumero / pessoaNumero);

		double resto = carroNumero % pessoaNumero;

		int resposta = JOptionPane.showConfirmDialog(null, "Gostaria de ver o resultado da divisão? ");

		if (resposta == 0) {
			JOptionPane.showMessageDialog(null, "Divisão para as pessoas deu " + divisao);
		} else {
			System.out.println("Não quis ver o resultado");
		}

		resposta = JOptionPane.showConfirmDialog(null, "Gostaria de ver o RESTO da divisão? ");

		if (resposta == 0) {
			JOptionPane.showMessageDialog(null, "O resto da divisão deu " + resto);
		}
	}

}
