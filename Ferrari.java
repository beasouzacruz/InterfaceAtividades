package InterFaceAtividades;

public class Ferrari implements Veiculo {
	@Override
	public void ligar() {
		System.out.println("a Ferrari está ligando");
	}

	@Override
	public void desligar() {
		System.out.println("a Ferrari está desligando");
	}

	@Override
	public void manobrar() {
		System.out.println("a Ferrari está sendo manobrada");
	}

	@Override
	public void engatar() {
		System.out.println("a Ferrari está engatando");
	}

	@Override
	public void acelerar() {
		System.out.println("a Ferrari está acelerando");
	}

	@Override
	public void frear() {
		System.out.println("a Ferrari está freando");
	}
}
