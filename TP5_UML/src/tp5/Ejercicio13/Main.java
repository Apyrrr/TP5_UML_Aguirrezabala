package tp5.Ejercicio13;

public class Main {

    public static void main(String[] args) {
        Usuario user = new Usuario("Akier Aguirrezabala", "akieraguirrezabala@gmail.com");
        GeneradorQR gen = new GeneradorQR();
        gen.generar("AAA-001", user); // dependencia de creación

    }
}
