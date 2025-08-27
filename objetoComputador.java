package InterFaceAtividades;

public class objetoComputador {

	public static void main(String[] args) {
		Gamer gamer1 = new Gamer();
		Gamer gamer2 = new Gamer();
		Gamer gamer3 = new Gamer();

		Home home1 = new Home();
		Home home2 = new Home();
		Home home3 = new Home();

		gamer1.ligar();
		gamer2.desligar();
		gamer2.abrirAplicativo();
		gamer3.navegarNaInternet();

		home1.ligar();
		home2.desligar();
		home2.abrirAplicativo();
		home3.navegarNaInternet();
	}
}