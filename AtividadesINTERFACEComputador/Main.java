package AtividadesINTERFACEComputador;

	public class Main {
	    public static void main(String[] args) {
	        Computador gamer = new Gamer();
	        Computador home = new Home();

	        gamer.ligar();
	        gamer.carregandoSistema();

	        home.ligar();
	        home.reiniciar();
	    }
	}
