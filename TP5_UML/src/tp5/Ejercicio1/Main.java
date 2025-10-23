package tp5.Ejercicio1;

public class Main {
    public static void main(String[] args) {
        Titular titular = new Titular("Akier Aguirrezabala", "46951534");
        Pasaporte pasaporte = new Pasaporte("AA000001", "2025-01-01", "foto.jpg", "JPEG");
        titular.setPasaporte(pasaporte);
        System.out.println("Pasaporte número: " + pasaporte.getNumero());
        System.out.println("Titular: " + pasaporte.getTitular().getNombre());
        System.out.println("Foto: " + pasaporte.getFoto().getImagen());
    }
    
}
