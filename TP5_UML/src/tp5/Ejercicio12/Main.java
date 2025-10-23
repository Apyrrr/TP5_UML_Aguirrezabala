package tp5.Ejercicio12;

public class Main {

    public static void main(String[] args) {
        Contribuyente contribuyente = new Contribuyente("Akier Aguirrezabala", "20-46951534-7");
        Impuesto impuesto = new Impuesto(50000.0, contribuyente);
        Calculadora calc = new Calculadora();
        calc.calcular(impuesto); // dependencia de uso

    }
}
