package AtividadesINTERFACECalculos;

public class Main {
    public static void main(String[] args) {
        Calculando calc = new Calculando();

        System.out.println("Soma: " + calc.somar(10, 5));
        System.out.println("Subtração: " + calc.sub(10, 5));
        System.out.println("Multiplicação: " + calc.mult(10, 5));
        System.out.println("Divisão: " + calc.div(10, 5));
        System.out.println("Exponenciação: " + calc.exp(2, 3)); // 2^3 = 8
    }
}

