package AtividadesINTERFACEComputador;

	public class Home implements Computador {

	    @Override
	    public void ligar() {
	        System.out.println("Computador Home ligado.");
	    }

	    @Override
	    public void reiniciar() {
	        System.out.println("Computador Home reiniciando.");
	    }

	    @Override
	    public void desligar() {
	        System.out.println("Computador Home desligado.");
	    }

	    @Override
	    public void carregandoSistema() {
	        System.out.println("Computador Home carregando sistema...");
	    }
	}