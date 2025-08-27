package InterFaceAtividades;

public class Calculando {

	public static void main(String[] args) {

		Calculando soma = new Calculando();
		Calculando sub = new Calculando();
		Calculando mult = new Calculando();
		Calculando div = new Calculando();
		Calculando exp = new Calculando();
		System.out.println("---------- SOMA ----------");
		System.out.println("O resultado da operação é: " + soma.soma());
		System.out.println("---------- SUBTRAÇÃO ----------");
		System.out.println("O resultado da operação é: " + sub.sub());
		System.out.println("---------- MULTIPLICAÇÃO ----------");
		System.out.println("O resultado da operação é: " + mult.mult());
		System.out.println("---------- DIVISÃO ----------");
		System.out.println("O resultado da operação é: " + div.div());
		System.out.println("---------- EXPONENCIAL ----------");
		System.out.println("O resultado da operação é: " + exp.exp());
	}
}
