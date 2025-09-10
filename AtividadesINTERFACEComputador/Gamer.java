package AtividadesINTERFACEComputador;

	public class Gamer implements Computador {

	    @Override
	    public void ligar() {
	        System.out.println("Computador Gamer ligado.");
	    }

	    @Override
	    public void reiniciar() {
	        System.out.println("Computador Gamer reiniciando.");
	    }

	    @Override
	    public void desligar() {
	        System.out.println("Computador Gamer desligado.");
	    }

	    @Override
	    public void carregandoSistema() {
	        System.out.println("Computador Gamer carregando sistema...");
	    }
	}


