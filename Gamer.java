package InterFaceAtividades;

public class Gamer implements Computador {
	@Override
	public void ligar() {
		System.out.println("computador gamer está ligando");
	}

	@Override
	public void desligar() {
		System.out.println("computador gamer está desligando");
	}

	@Override
	public void abrirAplicativo() {
		System.out.println("computador gamer está abrindo jogo");
	}

	@Override
	public void navegarNaInternet() {
		System.out.println("computador gamer está navegando na internet");
	}
}

public class Home implements Computador {
	@Override
	public void ligar() {
		System.out.println("computador gamer está ligando");
	}

	@Override
	public void desligar() {
		System.out.println("computador gamer está desligando");
	}

	@Override
	public void abrirAplicativo() {
		System.out.println("computador gamer está abrindo jogo");
	}

	@Override
	public void navegarNaInternet() {
		System.out.println("computador gamer está navegando na internet");
	}
}
