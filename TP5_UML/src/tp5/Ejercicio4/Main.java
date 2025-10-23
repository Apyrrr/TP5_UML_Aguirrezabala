package tp5.Ejercicio4;

public class Main {

    public static void main(String[] args) {
        Cliente cliente = new Cliente("Akier Aguirrezabala", "46951534");
        Banco banco = new Banco("Banco Nación", "20-99999999-7");
        TarjetaDeCredito tarjeta = new TarjetaDeCredito("1234-5678-9876-5432", "10/27", banco);
        cliente.setTarjeta(tarjeta);
        System.out.println("Cliente: " + tarjeta.getCliente().getNombre());
        System.out.println("Banco: " + tarjeta.getBanco().getNombre());

    }

}
