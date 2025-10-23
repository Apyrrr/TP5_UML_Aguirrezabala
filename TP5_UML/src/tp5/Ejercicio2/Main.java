package tp5.Ejercicio2;

public class Main {
    
    public static void main(String[] args) {
        Usuario usuario = new Usuario("Akier Aguirrezabala", "46951534");
        Bateria bateria = new Bateria("BAT-4000", 4000);
        Celular celular = new Celular("Iphone", "11", "356656421873463", bateria);
        usuario.setCelular(celular);
        System.out.println("Usuario: " + celular.getUsuario().getNombre());
        System.out.println("Batería: " + celular.getBateria().getModelo());
    }
    
}
