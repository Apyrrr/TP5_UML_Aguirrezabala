package tp5.Ejercicio11;

public class Main {

    public static void main(String[] args) {
        Artista artista = new Artista("50 Cent", "Hip-Hop");
        Cancion cancion = new Cancion("Candy Shop", artista);
        Reproductor r = new Reproductor();
        r.reproducir(cancion); // Dependencia de uso

    }
}
