package InterFaceAtividades;

import java.util.Scanner;

public class objetoCalculos {

	Scanner ler = new Scanner(System.in);
	int num1, num2;

	public void entradaDados() {
		System.out.println("Informe o primeiro número");
		num1 = ler.nextInt();
		System.out.println("Informe o segundo número");
		num2 = ler.nextInt();
	}

	public double somar() {
		entradaDados();
		return num1 + num2;
	}

	public double sub() {
		entradaDados();
		return num1 - num2;
	}

	public double mult() {
		entradaDados();
		return num1 * num2;
	}

	public int div() {
		entradaDados();
		return num1 / num2;
	}

	public int exp() {
		entradaDados();
		return (int) Math.pow(num1, num2);
	}
}
