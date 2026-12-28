package cursojava.operacoes;

public class EstruturaRepeticao {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		int numero = 0;

		while (numero <= 10) {
			System.out.println("O número atual é : " + numero);
			numero++;
		}

		// --------------------------------------------

		int numero2 = 0;
		do {
			System.out.println("O número atual é : " + numero2);
			numero2++;
		} while (numero2 <= 10);

		for (int numero3 = 0; numero3 <= 10; numero3++) {
			System.out.println("Numero atual é: " + numero3);
		}

		for (int numero4 = 10; numero4 >= 0; numero4--) {
			System.out.println("Numero atual é: " + numero4);
		}

		for (int numero5 = 0; numero5 <= 10; numero5++) {
			if (numero5 == 3) {
				System.out.println("Obaa, encontrei o número 3");
				System.out.println("Estou parando de executar...");
				break;
			}

		}

		for (int numero6 = 0; numero6 <= 10; numero6++) {
			if (numero6 == 3 || numero6 == 6 || numero6 == 8) {
				System.out.println("Obaa, encontrei o número " + numero6);
				continue;
			}
		}

	}

}
