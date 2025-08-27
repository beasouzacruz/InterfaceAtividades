package InterFaceAtividades;

public class Cadeira implements Assento	 {

	@Override
	public void arrastar() {
		System.out.println("A cadeira está sendo arrastada");
	}

	@Override
	public void levantar() {
		System.out.println("A cadeira está sendo levantada");
	}

	@Override
	public void girar() {
		System.out.println("A cadeira está girando");
	}

	@Override
	public void armazenar() {
		System.out.println("A cadeira está armazenando");
	}

	@Override
	public void empilhar() {
		System.out.println("A cadeira está sendo empilhada");
	}

}
